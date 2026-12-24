package maestro.drivers

import CdpTarget
import com.google.common.truth.Truth.assertThat
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.awaitCancellation
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withTimeout
import maestro.MaestroException
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.openqa.selenium.InvalidArgumentException
import org.openqa.selenium.TimeoutException
import org.openqa.selenium.WebDriver
import org.openqa.selenium.WebDriverException
import org.openqa.selenium.WebElement
import org.openqa.selenium.JavascriptExecutor
import java.time.Duration

class CdpWebDriverTest {

    private fun makeDriver() = CdpWebDriver(isStudio = false, isHeadless = false, screenSize = null)

    private fun target(id: String, type: String, url: String) =
        CdpTarget(id = id, title = id, url = url, type = type, webSocketDebuggerUrl = "ws://$id")

    @Test
    fun `focusedElement recovers when a reload interrupts the lookup`() {
        val field = mockk<WebElement>()
        val jsExecutor = mockk<JavascriptExecutor>()
        every { jsExecutor.executeScript("return document.activeElement") } throws
            WebDriverException("aborted by navigation") andThen null andThen field

        assertThat(makeDriver().focusedElement(jsExecutor)).isSameInstanceAs(field)
    }

    @Test
    fun `focusedElement fails when the browser keeps failing`() {
        val jsExecutor = mockk<JavascriptExecutor>()
        every { jsExecutor.executeScript("return document.activeElement") } throws WebDriverException("browser gone")

        assertThrows<WebDriverException> { makeDriver().focusedElement(jsExecutor) }
    }

    @Test
    fun `selectTarget prefers the window Selenium holds`() {
        val targets = listOf(
            target("popup", "browser_ui", "chrome://omnibox-popup.top-chrome/"),
            target("other-tab", "page", "https://example.com/"),
            target("under-test", "page", "https://www.saucedemo.com/"),
        )

        val selected = makeDriver().selectTarget(targets, windowHandle = "under-test")

        assertThat(selected?.id).isEqualTo("under-test")
    }

    @Test
    fun `selectTarget skips browser and extension targets when the handle is unknown`() {
        // Chrome 151 lists its omnibox WebUI first, and a profile with extensions adds more ahead
        // of the page. Evaluating against any of them reads the wrong DOM.
        val targets = listOf(
            target("worker", "service_worker", "chrome-extension://abc/service_worker.js"),
            target("popup", "browser_ui", "chrome://omnibox-popup.top-chrome/"),
            target("frame", "iframe", "chrome-untrusted://new-tab-page/one-google-bar"),
            target("under-test", "page", "https://www.saucedemo.com/"),
        )

        val selected = makeDriver().selectTarget(targets, windowHandle = null)

        assertThat(selected?.id).isEqualTo("under-test")
    }

    @Test
    fun `selectTarget falls back to an internal page when that is all there is`() {
        val targets = listOf(
            target("popup", "browser_ui", "chrome://omnibox-popup.top-chrome/"),
            target("newtab", "page", "chrome://newtab/"),
        )

        val selected = makeDriver().selectTarget(targets, windowHandle = null)

        assertThat(selected?.id).isEqualTo("newtab")
    }

    @Test
    fun `selectTarget returns null when no page target exists`() {
        val targets = listOf(target("popup", "browser_ui", "chrome://omnibox-popup.top-chrome/"))

        assertThat(makeDriver().selectTarget(targets, windowHandle = null)).isNull()
    }

    @Test
    fun `parseDomAsTreeNodes handles bounds as String`() {
        val dom = mapOf(
            "attributes" to mapOf("text" to "Button", "bounds" to "[10,20][110,60]"),
            "children" to emptyList<Any>(),
        )
        val node = makeDriver().parseDomAsTreeNodes(dom)
        assertThat(node.attributes["bounds"]).isEqualTo("[10,20][110,60]")
    }

    @Test
    fun `parseDomAsTreeNodes handles bounds as LinkedHashMap`() {
        val dom = mapOf(
            "attributes" to mapOf(
                "text" to "Button",
                "bounds" to mapOf("left" to 10, "top" to 20, "right" to 110, "bottom" to 60),
            ),
            "children" to emptyList<Any>(),
        )
        val node = makeDriver().parseDomAsTreeNodes(dom)
        assertThat(node.attributes["bounds"]).isEqualTo("[10,20][110,60]")
    }

    @Test
    fun `parseDomAsTreeNodes uses fallback for unknown bounds type`() {
        val dom = mapOf(
            "attributes" to mapOf("text" to "Button", "bounds" to 42L),
            "children" to emptyList<Any>(),
        )
        val node = makeDriver().parseDomAsTreeNodes(dom)
        assertThat(node.attributes["bounds"]).isEqualTo("[0,0][0,0]")
    }

    private fun driverWhoseNavigationThrows(error: WebDriverException): CdpWebDriver {
        val timeouts = mockk<WebDriver.Timeouts>()
        every { timeouts.pageLoadTimeout } returns Duration.ofSeconds(300)
        every { timeouts.pageLoadTimeout(any()) } returns timeouts

        val options = mockk<WebDriver.Options>()
        every { options.timeouts() } returns timeouts

        val selenium = mockk<WebDriver>()
        every { selenium.manage() } returns options
        every { selenium.get(any()) } throws error

        return makeDriver().apply { seleniumDriver = selenium }
    }

    @Test
    fun `launchApp fails with a MaestroException when the page cannot be opened`() {
        val driver = driverWhoseNavigationThrows(
            WebDriverException("unknown error: net::ERR_CONNECTION_REFUSED\n  (Session info: chrome=147.0)")
        )

        val error = assertThrows<MaestroException.UnableToLaunchApp> {
            driver.launchApp("http://127.0.0.1:1/", emptyMap())
        }

        assertThat(error.message)
            .isEqualTo("Unable to open http://127.0.0.1:1/: unknown error: net::ERR_CONNECTION_REFUSED")
    }

    @Test
    fun `launchApp launches nothing for an app id that is not a URL`() {
        val driver = driverWhoseNavigationThrows(InvalidArgumentException("invalid argument"))

        driver.launchApp("com.example.app", emptyMap())
    }

    @Test
    fun `launchApp continues when the page is still loading at the timeout`() {
        val driver = driverWhoseNavigationThrows(TimeoutException("timeout: Timed out receiving message from renderer"))

        driver.launchApp("https://example.com", emptyMap())
    }

    @Test
    fun `mobileEmulation leaves Chrome alone without a size or phone mode`() {
        assertThat(mobileEmulation(screenSize = null, isPhone = false)).isNull()
    }

    @Test
    fun `mobileEmulation sets the exact page size for a desktop run`() {
        val emulation = mobileEmulation(screenSize = "1440x900", isPhone = false)

        assertThat(emulation).isEqualTo(
            mapOf(
                "deviceMetrics" to mapOf(
                    "width" to 1440, "height" to 900, "pixelRatio" to 1.0, "touch" to false, "mobile" to false,
                ),
            )
        )
    }

    @Test
    fun `mobileEmulation emulates an iPhone at 390x844 in phone mode`() {
        val emulation = mobileEmulation(screenSize = null, isPhone = true)!!

        assertThat(emulation["deviceMetrics"]).isEqualTo(
            mapOf("width" to 390, "height" to 844, "pixelRatio" to 3.0, "touch" to true, "mobile" to true)
        )
        assertThat(emulation["userAgent"] as String).contains("iPhone")
    }

    @Test
    fun `mobileEmulation uses the given size in phone mode`() {
        val deviceMetrics = mobileEmulation(screenSize = "375x667", isPhone = true)!!["deviceMetrics"] as Map<*, *>

        assertThat(deviceMetrics["width"]).isEqualTo(375)
        assertThat(deviceMetrics["height"]).isEqualTo(667)
    }

    @Test
    fun `emulationCdpCommands repeats phone emulation for a new tab`() {
        val commands = emulationCdpCommands(mobileEmulation(screenSize = null, isPhone = true)!!).toMap()

        assertThat(commands["Emulation.setDeviceMetricsOverride"]).isEqualTo(
            mapOf("width" to 390, "height" to 844, "deviceScaleFactor" to 3.0, "mobile" to true)
        )
        assertThat(commands["Emulation.setTouchEmulationEnabled"]).isEqualTo(mapOf("enabled" to true, "maxTouchPoints" to 1))
        assertThat(commands["Emulation.setUserAgentOverride"]!!["userAgent"] as String).contains("iPhone")
    }

    @Test
    fun `emulationCdpCommands only sizes the page for a desktop run`() {
        val commands = emulationCdpCommands(mobileEmulation(screenSize = "1440x900", isPhone = false)!!)

        assertThat(commands.map { it.first }).containsExactly("Emulation.setDeviceMetricsOverride")
    }

    @Test
    fun `launchWhenReady returns the running setup once it is ready`() {
        val job = launchWhenReady(1_000, onLateFailure = {}) { onReady ->
            onReady()
            awaitCancellation()
        }

        assertThat(job.isActive).isTrue()
        job.cancel()
    }

    @Test
    fun `launchWhenReady cancels a setup that is not ready in time`() {
        val cancelled = CompletableDeferred<Unit>()

        assertThrows<TimeoutCancellationException> {
            launchWhenReady(100, onLateFailure = {}) {
                try {
                    awaitCancellation()
                } finally {
                    cancelled.complete(Unit)
                }
            }
        }

        runBlocking { withTimeout(1_000) { cancelled.await() } }
    }

    @Test
    fun `checkChromeVersion accepts the pinned major version`() {
        checkChromeVersion("$PINNED_CHROME_VERSION.0.8059.84")
    }

    @Test
    fun `checkChromeVersion names both versions on a mismatch`() {
        val error = assertThrows<IllegalStateException> { checkChromeVersion("159.0.8154.113") }

        assertThat(error).hasMessageThat().contains("Chrome $PINNED_CHROME_VERSION")
        assertThat(error).hasMessageThat().contains("Chrome 159.0.8154.113")
    }
}
