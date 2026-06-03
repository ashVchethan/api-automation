package qa.utils.reportportal;

import com.epam.reportportal.service.ReportPortal;
import lombok.extern.slf4j.Slf4j;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.util.Calendar;

/**
 * TestNG listener for ReportPortal integration.
 * Automatically logs test start, success, failure, and skip events.
 */
@Slf4j
public class ReportPortalTestListener implements ITestListener {

    @Override
    public void onStart(ITestContext context) {
        log.info("Test Suite Started: {}", context.getName());
    }

    @Override
    public void onTestStart(ITestResult result) {
        log.info("Test Started: {}.{}", result.getTestClass().getName(), result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        log.info("Test Passed: {}.{}", result.getTestClass().getName(), result.getMethod().getMethodName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        log.error("Test Failed: {}.{} - {}",
                result.getTestClass().getName(),
                result.getMethod().getMethodName(),
                result.getThrowable() != null ? result.getThrowable().getMessage() : "Unknown error");

        // Send failure details to ReportPortal
        sendFailureToReportPortal(result);
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        log.warn("Test Skipped: {}.{}", result.getTestClass().getName(), result.getMethod().getMethodName());
    }

    @Override
    public void onFinish(ITestContext context) {
        log.info("Test Suite Finished: {}. Passed: {}, Failed: {}, Skipped: {}",
                context.getName(),
                context.getPassedTests().size(),
                context.getFailedTests().size(),
                context.getSkippedTests().size());
    }

    private void sendFailureToReportPortal(ITestResult result) {
        Throwable throwable = result.getThrowable();
        if (throwable != null) {
            ReportPortal.emitLog(
                    throwable.getMessage(),
                    "ERROR",
                    Calendar.getInstance().getTime()
            );

            // Emit stack trace
            StringBuilder stackTrace = new StringBuilder();
            for (StackTraceElement element : throwable.getStackTrace()) {
                stackTrace.append(element.toString()).append("\n");
            }
            ReportPortal.emitLog(
                    stackTrace.toString(),
                    "ERROR",
                    Calendar.getInstance().getTime()
            );
        }
    }
}
