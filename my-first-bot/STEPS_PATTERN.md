# Test Steps Separation Pattern

## Overview
The framework now implements a **Test Steps Separation Pattern** where test steps are isolated into dedicated step classes (`SauceDemoSteps.java`) that can be reused across multiple test classes. This improves code maintainability, reusability, and follows the DRY (Don't Repeat Yourself) principle.

## Architecture

### Directory Structure
```
src/test/java/com/example/
├── tests/
│   ├── SauceDemoE2ETest.java          # Complete purchase flow test
│   ├── PartialPurchaseFlowTest.java   # Example: Reusing steps in different tests
│   └── AnotherTest.java               # Any other test classes
└── steps/
    ├── SauceDemoSteps.java            # Reusable SauceDemo test steps
    ├── LoginSteps.java                # (Future) Reusable login steps
    ├── CartSteps.java                 # (Future) Reusable cart operations
    └── CheckoutSteps.java             # (Future) Reusable checkout steps
```

## Benefits

1. **Code Reusability**: Steps can be used in multiple test classes without duplication
2. **Maintainability**: Changes to a step are made in one place and automatically reflected in all tests
3. **Clarity**: Test classes focus on test scenarios, not implementation details
4. **Scalability**: Easy to add new test scenarios by combining existing steps
5. **Better Reporting**: Each step is properly documented with @Step annotations for Allure reports

## Usage Example

### Example 1: Complete Purchase Flow
```java
public class SauceDemoE2ETest extends BaseTest {
    private SauceDemoSteps sauceDemoSteps;

    @BeforeMethod(alwaysRun = true)
    @Override
    public void setUp() {
        super.setUp();
        sauceDemoSteps = new SauceDemoSteps(browser.page(), pageManager);
    }

    @Test
    public void completePurchaseFlow() {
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
```

### Example 2: Reusing Steps in Different Test
```java
public class PartialPurchaseFlowTest extends BaseTest {
    private SauceDemoSteps sauceDemoSteps;

    @BeforeMethod(alwaysRun = true)
    @Override
    public void setUp() {
        super.setUp();
        sauceDemoSteps = new SauceDemoSteps(browser.page(), pageManager);
    }

    // Reuse same steps in different order/combination
    @Test
    public void partialPurchaseFlow() {
        sauceDemoSteps.launchSauceDemo(baseUrl);
        sauceDemoSteps.login(username, password);
        sauceDemoSteps.verifyDashboardDisplayed();
        sauceDemoSteps.sortProductsLowToHigh();
        sauceDemoSteps.addAllItemsToCart();
        // Stop here - different scenario
    }

    @Test
    public void loginOnlyTest() {
        sauceDemoSteps.launchSauceDemo(baseUrl);
        sauceDemoSteps.login(username, password);
        sauceDemoSteps.verifyDashboardDisplayed();
    }
}
```

## Creating New Step Classes

### Step 1: Create a New Step Class
```java
package com.example.steps;

import com.example.framework.manager.PageManager;
import io.qameta.allure.Step;
import org.slf4j.Logger;
import com.vibium.Page;

public class MyCustomSteps {
    private static final Logger log = LoggerUtil.getLogger(MyCustomSteps.class);
    private final Page page;
    private final PageManager pageManager;

    public MyCustomSteps(Page page, PageManager pageManager) {
        this.page = page;
        this.pageManager = pageManager;
    }

    @Step("My custom step")
    public void myCustomStep(String parameter) {
        // Implementation
        log.info("Executing custom step");
    }
}
```

### Step 2: Use in Test Class
```java
public class MyTest extends BaseTest {
    private MyCustomSteps customSteps;

    @BeforeMethod(alwaysRun = true)
    @Override
    public void setUp() {
        super.setUp();
        customSteps = new MyCustomSteps(browser.page(), pageManager);
    }

    @Test
    public void myTestMethod() {
        customSteps.myCustomStep("value");
    }
}
```

## Best Practices

1. **One Step Class per Feature**: Create separate step classes for different features (LoginSteps, CartSteps, etc.)
2. **Keep Steps Atomic**: Each step should represent a single, meaningful action
3. **Use @Step Annotation**: Annotate all public methods with `@Step` for Allure reporting
4. **Naming Convention**: Use descriptive method names that clearly indicate what the step does
5. **Constructor Injection**: Always accept `Page` and `PageManager` as constructor parameters
6. **Logging**: Add appropriate logging for debugging and reporting
7. **Screenshot Attachment**: Attach screenshots for visual reporting in Allure

## Advantages Over Original Design

### Before (All in Test Class)
```java
public class SauceDemoE2ETest extends BaseTest {
    @Test
    public void completePurchaseFlow() {
        browser.page().go(url);
        loginPage.login(username, password);
        // ... more steps
        // PROBLEM: Can't reuse in other tests
    }

    private void launchSauceDemo(String url) { ... }
    private void login(String username, String password) { ... }
    // ... many more private methods
}
```

**Issues**:
- ❌ Steps can't be reused in other test classes
- ❌ Test class becomes large and complex
- ❌ Code duplication across test classes
- ❌ Hard to maintain and update

### After (Separated Steps)
```java
public class SauceDemoE2ETest extends BaseTest {
    private SauceDemoSteps sauceDemoSteps;

    @Test
    public void completePurchaseFlow() {
        sauceDemoSteps.launchSauceDemo(url);
        sauceDemoSteps.login(username, password);
        // ... more steps
        // CAN be reused in other tests!
    }
}

public class PartialPurchaseFlowTest extends BaseTest {
    private SauceDemoSteps sauceDemoSteps;

    @Test
    public void partialFlow() {
        // Reuse same steps in different combination
        sauceDemoSteps.launchSauceDemo(url);
        sauceDemoSteps.login(username, password);
        sauceDemoSteps.addAllItemsToCart();
    }
}
```

**Benefits**:
- ✅ Steps are reusable across multiple test classes
- ✅ Test classes are clean and focused on scenarios
- ✅ No code duplication
- ✅ Easy to maintain and update
- ✅ Better test organization and structure

## Running Tests

```bash
# Run all tests
mvn test

# Run specific test class
mvn test -Dtest=SauceDemoE2ETest

# Run specific test method
mvn test -Dtest=SauceDemoE2ETest#completePurchaseFlow

# Run with environment
mvn test -Denv=dev

# Run with browser options
mvn test -Dbrowser.headless=true
```

## Allure Reporting

Each step is properly annotated with `@Step` which generates detailed Allure reports showing:
- Step execution sequence
- Step parameters
- Step results (pass/fail)
- Attached screenshots
- Execution time

This makes it easy to understand what happened during test execution and quickly identify failures.