package listeners;

import base.BaseTest;
import com.aventstack.extentreports.*;
        import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import utilities.ExtentManager;
import utilities.ScreenshotUtil;

public class TestListener extends BaseTest
        implements ITestListener {

    ExtentReports extent =
            ExtentManager.getReportInstance();

    ExtentTest test;

    @Override
    public void onTestStart(ITestResult result) {

        test = extent.createTest(
                result.getMethod().getMethodName()
        );
    }

    @Override
    public void onTestSuccess(ITestResult result) {

        test.pass("Test Passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {

        test.fail(result.getThrowable());

        // Capture Screenshot
        String screenshotPath =
                ScreenshotUtil.captureScreenshot(
                        driver,
                        result.getMethod().getMethodName()
                );

        try {

            test.addScreenCaptureFromPath(screenshotPath);

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {

        test.skip("Test Skipped");
    }

    @Override
    public void onFinish(ITestContext context) {

        extent.flush();
    }
}