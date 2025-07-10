package CommonMethods.listener;

import CommonMethods.utils.Driver;
import CommonMethods.utils.OutUtils;
import io.qameta.allure.Attachment;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class AllureReportListener implements ITestListener {

    private static final Logger log = LogManager.getLogger(AllureReportListener.class);

    private static String getTestMethodName(ITestResult result) {
        return result.getMethod().getConstructorOrMethod().getName();
    }
// To use Allure for reporting everytime set here
    @Attachment(value = "Page screenshot", type = "image/png")
    public byte[] saveScreenshotPNG(WebDriver driver) {
        try {
            return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
        } catch (Exception e) {
            log.error("Failed to capture screenshot: ", e);
            return new byte[0];
        }
    }

    @Attachment(value = "{0}", type = "text/plain")
    public static String saveTextLog(String message) {
        return message;
    }

    @Attachment(value = "{0}", type = "text/html")
    public static String attachHtml(String html) {
        return html;
    }

    @Override
    public synchronized void onStart(ITestContext context) {
        log.info("Starting Test Suite: " + context.getName());
        context.setAttribute("WebDriver", Driver.getDriver());
    }

    @Override
    public synchronized void onTestStart(ITestResult result) {
        log.info("Test started: " + getTestMethodName(result));
    }

    @Override
    public synchronized void onTestSuccess(ITestResult result) {
        log.info("Test succeeded: " + getTestMethodName(result));
    }

    @Override
    public synchronized void onTestFailure(ITestResult result) {
        log.error("Test failed: " + getTestMethodName(result), result.getThrowable());
        WebDriver driver = Driver.getDriver();
        if (driver != null) {
            log.info("Capturing screenshot for failed test: " + getTestMethodName(result));
            saveScreenshotPNG(driver);
        }
        saveTextLog(getTestMethodName(result) + " failed and screenshot taken!");
    }

    @Override
    public synchronized void onTestSkipped(ITestResult result) {
        log.info("Test skipped: " + getTestMethodName(result));
    }

    @Override
    public synchronized void onTestFailedButWithinSuccessPercentage(ITestResult result) {
        log.info("Test failed but is within success percentage: " + getTestMethodName(result));
    }

    @Override
    public synchronized void onFinish(ITestContext context) {
        log.info("Finished Test Suite: " + context.getName());
    }
}
