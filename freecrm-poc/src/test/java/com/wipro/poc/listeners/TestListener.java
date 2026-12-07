package com.wipro.poc.listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.wipro.poc.driver.DriverFactory;
import com.wipro.poc.utils.ScreenshotUtil;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

/** Builds the Extent HTML report and attaches a screenshot on failure. */
public class TestListener implements ITestListener {
    private static ExtentReports extent;
    private static final ThreadLocal<ExtentTest> TEST = new ThreadLocal<>();

    @Override
    public void onStart(ITestContext ctx) {
        ExtentSparkReporter spark = new ExtentSparkReporter("target/extent-report/index.html");
        spark.config().setReportName("FreeCRM Automation PoC");
        spark.config().setDocumentTitle("FreeCRM PoC - Test Report");
        extent = new ExtentReports();
        extent.attachReporter(spark);
        extent.setSystemInfo("Application", "https://www.freecrm.com (live)");
        extent.setSystemInfo("Stack", "Java + Selenium 4 + TestNG + Maven (POM)");
    }

    @Override
    public void onTestStart(ITestResult r) {
        String desc = r.getMethod().getDescription();
        TEST.set(extent.createTest(desc != null ? desc : r.getMethod().getMethodName()));
    }

    @Override
    public void onTestSuccess(ITestResult r) {
        TEST.get().pass("Passed");
    }

    @Override
    public void onTestFailure(ITestResult r) {
        TEST.get().fail(r.getThrowable());
        try {
            String img = ScreenshotUtil.base64(DriverFactory.get());
            TEST.get().fail("Screenshot at failure",
                    MediaEntityBuilder.createScreenCaptureFromBase64String(img).build());
        } catch (Exception ignored) { /* driver may already be closed */ }
    }

    @Override
    public void onTestSkipped(ITestResult r) {
        TEST.get().skip(r.getThrowable());
    }

    @Override
    public void onFinish(ITestContext ctx) {
        extent.flush();
    }
}
