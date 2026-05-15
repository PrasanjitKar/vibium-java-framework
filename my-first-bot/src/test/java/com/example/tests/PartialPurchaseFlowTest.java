package com.example.tests;

import com.example.framework.base.BaseTest;
import com.example.framework.utils.ConfigReader;
import com.example.framework.utils.LoggerUtil;
import com.example.steps.SauceDemoSteps;
import io.qameta.allure.Description;
import org.slf4j.Logger;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 * Example test demonstrating reuse of SauceDemoSteps across different test scenarios
 * This test reuses the same steps but combines them differently to test a partial flow
 */
public class PartialPurchaseFlowTest extends BaseTest {
    private static final Logger log = LoggerUtil.getLogger(PartialPurchaseFlowTest.class);
    private SauceDemoSteps sauceDemoSteps;

    @BeforeMethod(alwaysRun = true)
    @Override
    public void setUp() {
        super.setUp();
        sauceDemoSteps = new SauceDemoSteps(browser.page(), pageManager);
        log.info("SauceDemoSteps initialized for test: {}", getClass().getSimpleName());
    }

    @Description("Test partial purchase flow - user adds items and views cart without completing purchase")
    @Test(description = "Partial purchase flow - add items and verify cart")
    public void partialPurchaseFlow() {
        String baseUrl = ConfigReader.get("base.url");
        String username = ConfigReader.get("username");
        String password = ConfigReader.get("password");

        // Reusing steps from SauceDemoSteps
        sauceDemoSteps.launchSauceDemo(baseUrl);
        sauceDemoSteps.login(username, password);
        sauceDemoSteps.verifyDashboardDisplayed();
        sauceDemoSteps.sortProductsLowToHigh();
        sauceDemoSteps.addAllItemsToCart();
        sauceDemoSteps.navigateToCartAndRemoveItem();
        // Stop here without completing checkout
        log.info("Partial purchase flow completed - user viewed cart without completing purchase");
    }

    @Description("Test login and dashboard verification only")
    @Test(description = "Login and verify dashboard")
    public void loginAndVerifyDashboardTest() {
        String baseUrl = ConfigReader.get("base.url");
        String username = ConfigReader.get("username");
        String password = ConfigReader.get("password");

        // Reusing specific steps
        sauceDemoSteps.launchSauceDemo(baseUrl);
        sauceDemoSteps.login(username, password);
        sauceDemoSteps.verifyDashboardDisplayed();
        log.info("Login and dashboard verification completed");
    }
}