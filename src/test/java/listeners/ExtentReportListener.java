package listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import constants.FrameworkConstants;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;
import utils.ScreenshotUtils;

import java.io.File;
import java.util.Base64;

public class ExtentReportListener implements ITestListener, ISuiteListener {

    private static final ExtentReports extent = buildReporter();
    private static final ThreadLocal<ExtentTest> testNode = new ThreadLocal<>();

    private static ExtentReports buildReporter() {
        new File(FrameworkConstants.EXTENT_REPORTS_PATH).mkdirs();
        ExtentSparkReporter spark = new ExtentSparkReporter(
                FrameworkConstants.EXTENT_REPORTS_PATH + "index.html");
        spark.config().setReportName("Praana Automation Report");
        spark.config().setDocumentTitle("Praana Test Results");
        spark.config().setTheme(Theme.DARK);
        ExtentReports report = new ExtentReports();
        report.attachReporter(spark);
        return report;
    }

    @Override
    public void onFinish(ISuite suite) {
        extent.flush();
    }

    @Override
    public void onTestStart(ITestResult result) {
        String testName = result.getTestClass().getRealClass().getSimpleName()
                + " — " + result.getMethod().getMethodName();
        testNode.set(extent.createTest(testName));
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        testNode.get().pass("PASSED");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        testNode.get().fail(result.getThrowable());
        attachScreenshot();
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        testNode.get().skip("SKIPPED");
    }

    private static void attachScreenshot() {
        byte[] screenshot = ScreenshotUtils.captureAsBytes();
        if (screenshot != null) {
            testNode.get().addScreenCaptureFromBase64String(
                    Base64.getEncoder().encodeToString(screenshot));
        }
    }

    public static ExtentTest getTest() {
        return testNode.get();
    }
}
