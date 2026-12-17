
package com.demoworkshoputilities.listeners;

import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.demoworkshoputilities.utilities.ExtentReportManager;
import com.demoworkshoputilities.utilities.ScreenshotUtility;
import com.demoworkshoputilities.utilities.BaseClass;

public class TestListener implements ITestListener {

    private static ExtentReports extent;

    private static ThreadLocal<ExtentTest> test =
            new ThreadLocal<>();

    @Override
    public void onStart(org.testng.ITestContext context) {
        extent = ExtentReportManager.getExtentReports();
    }

    @Override
    public void onTestStart(ITestResult result) {

        ExtentTest extentTest =
                extent.createTest(result.getMethod().getMethodName());

        test.set(extentTest);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        test.get().pass("Test Passed Successfully");
    }

    @Override
    public void onTestFailure(ITestResult result) {

        test.get().fail(result.getThrowable());

        Object instance = result.getInstance();

        if (instance instanceof BaseClass) {

            BaseClass base = (BaseClass) instance;
            
            //   we will use this when we have to use basetest in login and register   
            //if (instance instanceof BaseTest) {

               // BaseTest base = (BaseTest) instance;

            try {
                ScreenshotUtility su =
                        new ScreenshotUtility(base.driver);

                String path = su.captureScreenshot(
                        result.getMethod().getMethodName()
                );

                test.get().addScreenCaptureFromPath(path);

            } catch (Exception e) {
                test.get().warning(
                        "Screenshot capture failed: " + e.getMessage()
                );
            }
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        test.get().skip("Test Skipped");
    }

    @Override
    public void onFinish(org.testng.ITestContext context) {
        extent.flush();
    }
}
