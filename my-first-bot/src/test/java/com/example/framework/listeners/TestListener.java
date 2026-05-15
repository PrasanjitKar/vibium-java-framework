package com.example.framework.listeners;

import com.example.framework.base.BaseTest;
import com.example.framework.utils.AllureUtil;
import com.example.framework.utils.LoggerUtil;
import com.vibium.Page;
import org.slf4j.Logger;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {
    private static final Logger log = LoggerUtil.getLogger(TestListener.class);

    @Override
    public void onStart(ITestContext context) {
        log.info("TestNG suite started: {}", context.getName());
    }

    @Override
    public void onFinish(ITestContext context) {
        log.info("TestNG suite finished: {}", context.getName());
    }

    @Override
    public void onTestStart(ITestResult result) {
        log.info("Starting test: {}", result.getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        log.info("Test passed: {}", result.getName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        log.error("Test failed: {}", result.getName(), result.getThrowable());
        attachFailureDetails(result);
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        log.warn("Test skipped: {}", result.getName());
    }

    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
        log.warn("Test failed within success percentage: {}", result.getName());
    }

    private void attachFailureDetails(ITestResult result) {
        Object instance = result.getInstance();
        if (instance instanceof BaseTest) {
            BaseTest base = (BaseTest) instance;
            if (base.getBrowser() != null) {
                try {
                    Page page = base.getBrowser().page();
                    byte[] screenshot = page.screenshot();
                    AllureUtil.attachScreenshot("Failure screenshot - " + result.getName(), screenshot);
                } catch (Exception e) {
                    log.warn("Unable to capture screenshot for {}", result.getName(), e);
                }
            }
        }
        AllureUtil.attachText("Failure reason", result.getThrowable() == null ? "Unknown" : result.getThrowable().toString());
    }
}
