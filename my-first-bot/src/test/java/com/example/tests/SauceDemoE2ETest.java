package com.example.tests;

import com.example.framework.base.BaseTest;
import com.example.framework.utils.ConfigReader;
import com.example.framework.utils.LoggerUtil;
import com.example.steps.SauceDemoSteps;
import io.qameta.allure.Description;
import org.slf4j.Logger;
import org.testng.annotations.BeforeMethod;

public class SauceDemoE2ETest extends BaseTest {
    private static final Logger log = LoggerUtil.getLogger(SauceDemoE2ETest.class);
    private SauceDemoSteps sauceDemoSteps;

    @BeforeMethod(alwaysRun = true)
    @Override
    public void setUp() {
        super.setUp();
        // Initialize steps with page and pageManager
        sauceDemoSteps = new SauceDemoSteps(browser.page(), pageManager);
        log.info("SauceDemoSteps initialized for test: {}", getClass().getSimpleName());
    }

    @Description("End-to-end test for successful purchase on SauceDemo")
    @org.testng.annotations.Test(description = "Complete purchase flow from login to order completion")
    public void completePurchaseFlow() {
        String baseUrl = ConfigReader.get("base.url");
        String username = ConfigReader.get("username");
        String password = ConfigReader.get("password");
        String firstName = ConfigReader.get("first.name");
        String lastName = ConfigReader.get("last.name");
        String zipCode = ConfigReader.get("zip.code");

        sauceDemoSteps.launchSauceDemo(baseUrl);
        sauceDemoSteps.login(username, password);
        sauceDemoSteps.verifyDashboardDisplayed();
        sauceDemoSteps.sortProductsLowToHigh();
        sauceDemoSteps.addAllItemsToCart();
        sauceDemoSteps.navigateToCartAndRemoveItem();
        sauceDemoSteps.proceedToCheckout();
        sauceDemoSteps.fillCheckoutInformation(firstName, lastName, zipCode);
        sauceDemoSteps.verifyCheckoutOverview();
        sauceDemoSteps.finishCheckout();
        sauceDemoSteps.verifyOrderCompletionAndReturnHome();
    }
}
