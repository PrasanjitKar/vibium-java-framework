package com.example.steps;

import com.example.framework.manager.PageManager;
import com.example.framework.pages.*;
import com.example.framework.utils.AllureUtil;
import com.example.framework.utils.LoggerUtil;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import org.slf4j.Logger;
import org.testng.Assert;
import com.vibium.Page;

/**
 * SauceDemoSteps - Contains reusable test steps for SauceDemo application
 * These steps can be used across multiple test classes for better code reusability
 */
public class SauceDemoSteps {
    private static final Logger log = LoggerUtil.getLogger(SauceDemoSteps.class);
    private final Page page;
    private final PageManager pageManager;

    public SauceDemoSteps(Page page, PageManager pageManager) {
        this.page = page;
        this.pageManager = pageManager;
    }

    @Step("Launch SauceDemo website")
    public void launchSauceDemo(String url) {
        log.info("Launching SauceDemo application at URL: {}", url);
        
        page.go(url);
        page.sleep(1000);
        
        String pageTitle = page.title();
        String currentUrl = page.url();
        
        log.info("Page title: {}", pageTitle);
        log.info("Current URL: {}", currentUrl);
        
        attachStepReport("Launch the Application.", 
            "URL: " + url + "\n" +
            "Page Title: " + pageTitle + "\n" +
            "Current URL: " + currentUrl);    
    }

    @Step("Login with username: {username}")
    public void login(String username, String password) {
        log.info("Performing login with username: {}", username);
        
        LoginPage loginPage = pageManager.getLoginPage();
        loginPage.login(username, password);
        page.sleep(1000);
        
        log.info("Login successful for username: {}", username);
        attachStepReport("User Logins Successfully.",
            "Username: " + username + "\n" +
            "Status: Login Successful");
    }

    @Step("Verify dashboard is displayed")
    public void verifyDashboardDisplayed() {
        log.info("Verifying dashboard is displayed");
        
        LoginPage loginPage = pageManager.getLoginPage();
        boolean isDashboardDisplayed = loginPage.isDashboardDisplayed();
        
        Assert.assertTrue(isDashboardDisplayed, "Dashboard should be displayed after login");
        log.info("Dashboard verified successfully");
        
        attachStepReport("Dashboard Verification", "Verify Dashboard Successfully.",
            "Dashboard Displayed: " + isDashboardDisplayed + "\n" +
            "Status: Verified Successfully");    
    }

    @Step("Sort products by price low to high")
    public void sortProductsLowToHigh() {
        log.info("Sorting products by price: Low to High");
        
        DashboardPage dashboard = pageManager.getDashboardPage();
        dashboard.sortByPriceLowToHigh();
        page.sleep(1000);
        
        log.info("Products sorted successfully");
        attachStepReport("Product Sorting Verificaton.",
            "Sort Option: Price (Low to High)\n" +
            "Status: Products Sorted Successfully");    
    }

    @Step("Add all items to cart")
    public void addAllItemsToCart() {
        log.info("Adding all items to cart");
        
        DashboardPage dashboard = pageManager.getDashboardPage();
        dashboard.addAllItemsToCart();
        page.sleep(1000);
        
        log.info("All items added to cart successfully");
        attachStepReport("Add Items to Cart", "Add Items to Cart Successfully.",
            "Action: Added All Available Items to Cart\n" +
            "Status: All Items Added Successfully");    
    }

    @Step("Navigate to cart and remove one product")
    public void navigateToCartAndRemoveItem() {
        log.info("Navigating to cart and removing one item");
        
        DashboardPage dashboard = pageManager.getDashboardPage();
        dashboard.goToCart();
        page.sleep(500);
        
        CartPage cart = pageManager.getCartPage();
        cart.removeFirstItem();
        page.sleep(500);
        
        log.info("Navigated to cart and removed one item successfully");
        attachStepReport("Cart Operations", "Cart Operations Verification.",
            "Action: Navigated to Cart\n" +
            "Action: Removed First Item from Cart\n" +
            "Status: Item Removed Successfully");    
    }

    @Step("Proceed to checkout")
    public void proceedToCheckout() {
        log.info("Proceeding to checkout");
        
        CartPage cart = pageManager.getCartPage();
        cart.proceedToCheckout();
        page.sleep(1000);
        
        log.info("Proceeded to checkout successfully");
        attachStepReport("Verify Checkout Process.",
            "Action: Clicked Proceed to Checkout Button\n" +
            "Status: Checkout Process Initiated Successfully");    
    }

    @Step("Fill checkout information")
    public void fillCheckoutInformation(String firstName, String lastName, String zipCode) {
        log.info("Filling checkout information - FirstName: {}, LastName: {}, ZipCode: {}", 
            firstName, lastName, zipCode);
        
        CheckoutInfoPage checkoutInfo = pageManager.getCheckoutInfoPage();
        checkoutInfo.fillCheckoutInfo(firstName, lastName, zipCode);
        page.sleep(500);
        
        log.info("Checkout information filled successfully");
        attachStepReport("Fill the Checkout Information.",
            "First Name: " + firstName + "\n" +
            "Last Name: " + lastName + "\n" +
            "Zip Code: " + zipCode + "\n" +
            "Status: Information Filled Successfully");    
    }

    @Step("Verify checkout overview")
    public void verifyCheckoutOverview() {
        log.info("Verifying checkout overview");
        
        boolean isCheckoutOverviewDisplayed = page.find(".checkout_summary_container") != null;
        Assert.assertTrue(isCheckoutOverviewDisplayed, "Checkout overview should be displayed");
        
        log.info("Checkout overview verified successfully");
        attachStepReport("Checkout Overview Verification.",
            "Checkout Summary Container Displayed: " + isCheckoutOverviewDisplayed + "\n" +
            "Status: Checkout Overview Verified Successfully");    
    }

    @Step("Finish checkout")
    public void finishCheckout() {
        log.info("Finishing checkout");
        
        CheckoutOverviewPage overview = pageManager.getCheckoutOverviewPage();
        overview.finishCheckout();
        page.sleep(1000);
        
        log.info("Checkout finished successfully");
        attachStepReport("Finish Checkout", "Checkout Complete Verification.",
            "Action: Clicked Finish Button\n" +
            "Status: Checkout Completed Successfully");    
    }

    @Step("Verify order completion and return to dashboard")
    public void verifyOrderCompletionAndReturnHome() {
        log.info("Verifying order completion");
        
        CheckoutOverviewPage overview = pageManager.getCheckoutOverviewPage();
        boolean isOrderComplete = overview.isOrderComplete();
        Assert.assertTrue(isOrderComplete, "Order should be complete");
        
        log.info("Order complete. Returning to dashboard");
        overview.backToHome();
        
        boolean isDashboardDisplayed = pageManager.getLoginPage().isDashboardDisplayed();
        Assert.assertTrue(isDashboardDisplayed, "Should be back to dashboard");
        
        log.info("Successfully returned to dashboard");
        attachStepReport("Order Completion Verification.",
            "Order Complete Status: " + isOrderComplete + "\n" +
            "Dashboard Displayed: " + isDashboardDisplayed + "\n" +
            "Status: Order Flow Completed and Dashboard Verified Successfully");    
    }

    /**
     * Combined helper method to attach both screenshot and detailed step information to Allure reports
     * This ensures screenshots and details appear together in the Allure report
     */
    private void attachStepReport(String screenshotLabel, String detailsTitle, String detailsContent) {
        try {
            // Attach detailed text information first
            Allure.addAttachment(detailsTitle, "text/plain", detailsContent);
            // Then attach screenshot
            byte[] screenshot = page.screenshot();
            AllureUtil.attachScreenshot(screenshotLabel + " - screenshot", screenshot);
            
        } catch (Exception e) {
            log.warn("Unable to attach step report for: {}", screenshotLabel, e);
        }
    }


    private void attachStepReport( String detailsTitle, String detailsContent) {
        try {
            // Attach detailed text information first
            Allure.addAttachment(detailsTitle, "text/plain", detailsContent);
            
        } catch (Exception e) {
            log.warn("Unable to attach step report for: {}", e);
        }
    }

}