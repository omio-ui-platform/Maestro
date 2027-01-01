package maestro.ai.openai

import com.google.common.truth.Truth.assertThat
import io.ktor.client.HttpClient
import kotlinx.coroutines.runBlocking
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.jsonObject
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import org.apache.logging.log4j.Level
import org.apache.logging.log4j.LogManager
import org.apache.logging.log4j.core.LogEvent
import org.apache.logging.log4j.core.Logger
import org.apache.logging.log4j.core.appender.AbstractAppender
import org.apache.logging.log4j.core.config.Property
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

/**
 * A rate-limited key is waited out on the same key, as long as OpenAI asks, before it counts as
 * refused; and a model that refused `temperature` once is not sent it again.
 */
class OpenAIRateLimitTest {

    private lateinit var server: MockWebServer
    private val waits = mutableListOf<Long>()
    private val warnings = mutableListOf<String>()
    private val appender = object : AbstractAppender("openai-rate-limit-test", null, null, true, Property.EMPTY_ARRAY) {
        override fun append(event: LogEvent) {
            if (event.level == Level.WARN) warnings += event.message.formattedMessage
        }
    }
    private val openAiLogger = LogManager.getLogger(OpenAI::class.java) as Logger

    @BeforeEach
    fun setUp() {
        server = MockWebServer().apply { start() }
        appender.start()
        openAiLogger.addAppender(appender)
        openAiLogger.level = Level.ALL
    }

    @AfterEach
    fun tearDown() {
        openAiLogger.removeAppender(appender)
        server.shutdown()
    }

    private fun client(fallback: OpenAI.Fallback? = null) = OpenAI(
        defaultModel = "gpt-6-sol",
        httpClient = HttpClient(),
        apiKey = "primary-key",
        fallback = fallback,
        apiUrl = server.url("/v1/chat/completions").toString(),
        wait = { waits += it },
    )

    private fun ok() = MockResponse().setResponseCode(200).setBody(
        """{"id":"x","object":"chat.completion","created":1,"model":"m","choices":[{"index":0,"message":{"role":"assistant","content":"fine"}}]}"""
    )

    // The body OpenAI sent in the 30 Dec 2026 failure, with the project and organisation left out.
    private fun rateLimited(tryAgainIn: String = "10.996s") = MockResponse().setResponseCode(429).setBody(
        """{"error":{"message":"Rate limit reached for gpt-6-sol on tokens per min (TPM): Limit 90699, Used 53125, Requested 54196. Please try again in $tryAgainIn. Visit https://platform.openai.com/account/rate-limits to learn more.","type":"tokens","param":null,"code":"rate_limit_exceeded"}}"""
    )

    private fun temperatureRefused() = MockResponse().setResponseCode(400).setBody(
        """{"error":{"message":"Unsupported value: 'temperature'","type":"invalid_request_error","param":"temperature","code":"unsupported_value"}}"""
    )

    private fun requestJson() = Json.parseToJsonElement(server.takeRequest().body.readUtf8()).jsonObject

    @Test
    fun `rate limited - waits as long as OpenAI asks, then retries the same key`() {
        server.enqueue(rateLimited("10.996s"))
        server.enqueue(ok())

        val result = runBlocking { client(OpenAI.Fallback(apiKey = "fallback-key")).chatCompletion("prompt") }

        assertThat(result.response).isEqualTo("fine")
        assertThat(waits).containsExactly(10_996L + 250L)
        assertThat(server.requestCount).isEqualTo(2)
        assertThat(server.takeRequest().getHeader("Authorization")).isEqualTo("Bearer primary-key")
        assertThat(server.takeRequest().getHeader("Authorization")).isEqualTo("Bearer primary-key")
        assertThat(warnings).containsExactly("OpenAI rate-limited gpt-6-sol; waiting 11246ms, then retrying the same key (1 of 3)")
    }

    @Test
    fun `reads milliseconds, seconds and the retry-after-ms header`() {
        server.enqueue(rateLimited("450ms"))
        server.enqueue(rateLimited("2.5s"))
        server.enqueue(rateLimited().setHeader("retry-after-ms", "1200"))
        server.enqueue(ok())

        runBlocking { client().chatCompletion("prompt") }

        assertThat(waits).containsExactly(450L + 250L, 2_500L + 250L, 1_200L + 250L).inOrder()
    }

    @Test
    fun `still rate limited after three waits - falls back to the fallback key`() {
        repeat(4) { server.enqueue(rateLimited("1s")) }
        server.enqueue(ok())

        val result = runBlocking { client(OpenAI.Fallback(apiKey = "fallback-key")).chatCompletion("prompt") }

        assertThat(result.response).isEqualTo("fine")
        assertThat(waits).hasSize(3)
        assertThat(server.requestCount).isEqualTo(5)
        repeat(4) { assertThat(server.takeRequest().getHeader("Authorization")).isEqualTo("Bearer primary-key") }
        assertThat(server.takeRequest().getHeader("Authorization")).isEqualTo("Bearer fallback-key")
    }

    @Test
    fun `a wait past the one-minute budget (2 minutes) is not taken - the refusal stands`() {
        server.enqueue(rateLimited("2m0s"))

        val e = assertThrows<Exception> { runBlocking { client().chatCompletion("prompt") } }

        assertThat(e.message).startsWith("Failed to complete request to OpenAI: 429")
        assertThat(waits).isEmpty()
        assertThat(server.requestCount).isEqualTo(1)
    }

    @Test
    fun `out of credit is not a rate limit - no wait, straight to the fallback`() {
        server.enqueue(
            MockResponse().setResponseCode(429).setBody(
                """{"error":{"message":"You have no credits remaining. Please try again in 1s.","type":"insufficient_quota","code":"credit_balance_exhausted"}}"""
            )
        )
        server.enqueue(ok())

        runBlocking { client(OpenAI.Fallback(apiKey = "fallback-key")).chatCompletion("prompt") }

        assertThat(waits).isEmpty()
        server.takeRequest()
        assertThat(server.takeRequest().getHeader("Authorization")).isEqualTo("Bearer fallback-key")
    }

    @Test
    fun `a model that refused temperature is not sent it again`() {
        server.enqueue(temperatureRefused())
        server.enqueue(ok())
        server.enqueue(ok())
        val openAi = client()

        runBlocking {
            openAi.chatCompletion("first")
            openAi.chatCompletion("second")
        }

        assertThat(server.requestCount).isEqualTo(3)
        assertThat(requestJson().containsKey("temperature")).isTrue()
        assertThat(requestJson().containsKey("temperature")).isFalse()
        // The second command goes out once, without temperature.
        assertThat(requestJson().containsKey("temperature")).isFalse()
    }

    @Test
    fun `the remembered refusal holds for a new client on the same endpoint`() {
        server.enqueue(temperatureRefused())
        server.enqueue(ok())
        server.enqueue(ok())

        runBlocking {
            client().chatCompletion("first")
            client().chatCompletion("second")
        }

        assertThat(server.requestCount).isEqualTo(3)
        server.takeRequest()
        server.takeRequest()
        assertThat(requestJson().containsKey("temperature")).isFalse()
    }
}
