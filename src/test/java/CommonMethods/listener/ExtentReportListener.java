package CommonMethods.listener;

import CommonMethods.utils.OutUtils;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ExtentReportListener implements ITestListener {
    private static final Logger log = LogManager.getLogger(ExtentReportListener.class);
    private static ExtentReports extent = OutUtils.getExtentReportObject();
    private static ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();

    @Override
    public synchronized void onTestStart(ITestResult result) {
        ExtentTest test = extent.createTest(result.getMethod().getMethodName());
        extentTest.set(test);
        log.info("Test started: " + result.getMethod().getMethodName());
    }

    @Override
    public synchronized void onTestSuccess(ITestResult result) {
        extentTest.get().log(Status.PASS, "Test passed successfully.");
        extentTest.get().assignCategory("Success");
        log.info("Test passed: " + result.getMethod().getMethodName());
    }

    @Override
    public synchronized void onTestFailure(ITestResult result) {
        log.error("Test failed: " + result.getMethod().getMethodName(), result.getThrowable());
        try {
            String testName = result.getMethod().getMethodName();
            String destFilePath = OutUtils.takeScreenShotPage(testName);
            String destFullFilePath = OutUtils.takeFullScreenshot(testName);
            extentTest.get().fail(result.getThrowable());
            extentTest.get().addScreenCaptureFromPath(destFilePath, testName);
            extentTest.get().addScreenCaptureFromPath(destFullFilePath, testName);
            extentTest.get().assignCategory("Failed");
        } catch (Exception e) {
            log.error("Failed to capture screenshot for test: " + result.getMethod().getMethodName(), e);
        }
    }

    @Override
    public synchronized void onFinish(ITestContext context) {
        log.info("All tests finished.");
        extent.flush();
    }
}
