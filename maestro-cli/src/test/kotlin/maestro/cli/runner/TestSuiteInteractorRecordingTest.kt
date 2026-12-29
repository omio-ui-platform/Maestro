package maestro.cli.runner

import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.runBlocking
import maestro.Maestro
import maestro.cli.report.ReportFormat
import maestro.cli.report.ReporterFactory
import maestro.orchestra.workspace.WorkspaceExecutionPlanner.ExecutionPlan
import maestro.orchestra.workspace.WorkspaceExecutionPlanner.FlowSequence
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.io.TempDir
import java.nio.file.Path
import kotlin.io.path.writeText

class TestSuiteInteractorRecordingTest {

    @TempDir
    lateinit var dir: Path

    private val maestro = mockk<Maestro>(relaxed = true)

    @Test
    fun `recordAll records an attempt that can still be retried`() {
        runFirstAttempt(recordAll = true)

        coVerify(exactly = 1) { maestro.startScreenRecording(any()) }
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

    private fun runFirstAttempt(
        recordAll: Boolean,
        recordingEnabled: Boolean = true,
        buildNumber: String? = "7",
    ) {
        val flow = dir.resolve("flow.yaml").apply { writeText("appId: com.example\n---\n- evalScript: \${1}\n") }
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
}
