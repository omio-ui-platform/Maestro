package maestro.cli.runner

import com.google.common.truth.Truth.assertThat
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.runBlocking
import maestro.Maestro
import maestro.ScreenRecording
import maestro.cli.report.ReportFormat
import maestro.cli.report.ReporterFactory
import maestro.orchestra.workspace.WorkspaceExecutionPlanner.ExecutionPlan
import maestro.orchestra.workspace.WorkspaceExecutionPlanner.FlowSequence
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.io.TempDir
import java.io.File
import java.nio.file.Path
import kotlin.io.path.writeText

class TestSuiteInteractorRecordingTest {

    @TempDir
    lateinit var dir: Path

    private val maestro = mockk<Maestro>(relaxed = true)
    private var filesWhileRecording = emptyList<File>()

    @BeforeEach
    fun setUp() {
        coEvery { maestro.startScreenRecording(any()) } answers {
            filesWhileRecording = recordingFiles()
            mockk<ScreenRecording>(relaxed = true)
        }
    }

    @Test
    fun `recordAll records an attempt that can still be retried and leaves no file behind`() {
        runFirstAttempt(recordAll = true)

        assertThat(filesWhileRecording).hasSize(1)
        assertThat(recordingFiles()).isEmpty()
    }

    @Test
    fun `without recordAll an attempt that can still be retried is not recorded`() {
        runFirstAttempt(recordAll = false)

        coVerify(exactly = 0) { maestro.startScreenRecording(any()) }
    }

    @Test
    fun `recordAll does not override --no-record`() {
        runFirstAttempt(recordAll = true, recordingEnabled = false)

        coVerify(exactly = 0) { maestro.startScreenRecording(any()) }
    }

    @Test
    fun `recordAll still needs the build metadata that names the video`() {
        runFirstAttempt(recordAll = true, buildNumber = null)

        coVerify(exactly = 0) { maestro.startScreenRecording(any()) }
    }

    @Test
    fun `a recording that fails to start leaves no file behind`() {
        coEvery { maestro.startScreenRecording(any()) } answers {
            filesWhileRecording = recordingFiles()
            error("no recorder")
        }

        runFirstAttempt(recordAll = true)

        assertThat(filesWhileRecording).hasSize(1)
        assertThat(recordingFiles()).isEmpty()
    }

    private fun runFirstAttempt(
        recordAll: Boolean,
        recordingEnabled: Boolean = true,
        buildNumber: String? = "7",
    ) {
        val flow = dir.resolve("$FLOW_NAME.yaml").apply { writeText("appId: com.example\n---\n- evalScript: \${1}\n") }
        runBlocking {
            TestSuiteInteractor(
                maestro = maestro,
                reporter = ReporterFactory.buildReporter(ReportFormat.NOOP, null),
                recordingEnabled = recordingEnabled,
                recordAll = recordAll,
                attemptNumber = 1,
                maxRetries = 2,
                buildName = "local",
                buildNumber = buildNumber,
                deviceName = "Chrome",
            ).runTestSuite(
                executionPlan = ExecutionPlan(flowsToRun = listOf(flow), sequence = FlowSequence(emptyList())),
                reportOut = null,
                env = emptyMap(),
                debugOutputPath = dir,
            )
        }
    }

    private fun recordingFiles(): List<File> =
        File(System.getProperty("java.io.tmpdir")).listFiles { file -> file.name.startsWith("$FLOW_NAME-") }
            .orEmpty().toList()

    private companion object {
        const val FLOW_NAME = "test-suite-interactor-recording-test"
    }
}
