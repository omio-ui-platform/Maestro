package maestro.cli.runner

import com.google.common.truth.Truth.assertThat
import io.mockk.coEvery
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
    fun `a recording has a file of its own that is deleted when the flow ends`() {
        runLastAttempt()

        assertThat(filesWhileRecording).hasSize(1)
        assertThat(recordingFiles()).isEmpty()
    }

    @Test
    fun `a recording that fails to start leaves no file behind`() {
        coEvery { maestro.startScreenRecording(any()) } answers {
            filesWhileRecording = recordingFiles()
            error("no recorder")
        }

        runLastAttempt()

        assertThat(filesWhileRecording).hasSize(1)
        assertThat(recordingFiles()).isEmpty()
    }

    private fun runLastAttempt() {
        val flow = dir.resolve("$FLOW_NAME.yaml").apply { writeText("appId: com.example\n---\n- evalScript: \${1}\n") }
        runBlocking {
            TestSuiteInteractor(
                maestro = maestro,
                reporter = ReporterFactory.buildReporter(ReportFormat.NOOP, null),
                buildName = "local",
                buildNumber = "7",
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
