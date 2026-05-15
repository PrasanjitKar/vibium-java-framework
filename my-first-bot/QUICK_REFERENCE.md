# Quick Reference: Test Steps Pattern

## 🚀 Quick Start

### 1. Create a New Steps Class

```java
// File: src/test/java/com/example/steps/MyFeatureSteps.java
package com.example.steps;

import com.example.framework.manager.PageManager;
import io.qameta.allure.Step;
import org.slf4j.Logger;
import com.vibium.Page;

public class MyFeatureSteps {
    private static final Logger log = LoggerUtil.getLogger(MyFeatureSteps.class);
    private final Page page;
    private final PageManager pageManager;

    // Constructor: Always accept Page and PageManager
    public MyFeatureSteps(Page page, PageManager pageManager) {
        this.page = page;
        this.pageManager = pageManager;
    }

    // Add @Step annotation to all public methods
    @Step("Step description with {parameter}")
    public void stepName(String parameter) {
        // Implementation
        log.info("Executing step with parameter: {}", parameter);
    }
}
```

### 2. Use Steps in Test Class

```java
// File: src/test/java/com/example/tests/MyTest.java
package com.example.tests;

import com.example.framework.base.BaseTest;
import com.example.steps.MyFeatureSteps;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class MyTest extends BaseTest {
    private MyFeatureSteps mySteps;

    @BeforeMethod(alwaysRun = true)
    @Override
    public void setUp() {
        super.setUp();
        // Initialize steps with page and pageManager
        mySteps = new MyFeatureSteps(browser.page(), pageManager);
    }

    @Test
    public void myTestScenario() {
        mySteps.stepName("value");
        // Use other steps
    }
}
```

---

## 📋 Common Patterns

### Pattern 1: Simple Action Step
```java
@Step("Click on login button")
public void clickLoginButton() {
    LoginPage loginPage = pageManager.getLoginPage();
    loginPage.clickButton();
}
```

### Pattern 2: Action with Parameters
```java
@Step("Fill login form with {username} and {password}")
public void fillLoginForm(String username, String password) {
    LoginPage loginPage = pageManager.getLoginPage();
    loginPage.enterUsername(username);
    loginPage.enterPassword(password);
}
```

### Pattern 3: Verification Step
```java
@Step("Verify user is logged in")
public void verifyLoggedIn() {
    LoginPage loginPage = pageManager.getLoginPage();
    Assert.assertTrue(loginPage.isLoggedIn(), "User should be logged in");
    log.info("User verified as logged in");
}
```

### Pattern 4: Navigation Step
```java
@Step("Navigate to checkout page")
public void navigateToCheckout() {
    CartPage cartPage = pageManager.getCartPage();
    cartPage.proceedToCheckout();
    log.info("Navigated to checkout");
}
```

### Pattern 5: Complex Multi-Page Step
```java
@Step("Add product to cart and verify")
public void addProductAndVerify(String productName) {
    DashboardPage dashboard = pageManager.getDashboardPage();
    dashboard.findProduct(productName);
    dashboard.addToCart();
    
    CartPage cart = pageManager.getCartPage();
    cart.openCart();
    Assert.assertTrue(cart.isProductInCart(productName), 
        "Product should be in cart");
    log.info("Product {} added to cart", productName);
}
```

---

## 🎯 Best Practices

| Do ✅ | Don't ❌ |
|------|---------|
| Use @Step annotation | Mix multiple features in one step |
| Accept Page and PageManager in constructor | Create page objects inside steps |
| Add logging to each step | Have steps that don't log anything |
| Use descriptive step names | Use vague names like "do something" |
| One step = one logical action | Put multiple actions in one step |
| Attach screenshots to steps | Forget to add visual evidence |
| Use pageManager for page access | Directly create page objects |
| Group related steps in one class | Mix unrelated steps in one class |

---

## 📊 Existing Steps Available

### SauceDemoSteps
- `launchSauceDemo(String url)` - Navigate to application
- `login(String username, String password)` - User login
- `verifyDashboardDisplayed()` - Verify dashboard visibility
- `sortProductsLowToHigh()` - Sort products by price
- `addAllItemsToCart()` - Add all products to cart
- `navigateToCartAndRemoveItem()` - Go to cart and remove item
- `proceedToCheckout()` - Initiate checkout
- `fillCheckoutInformation(...)` - Enter checkout details
- `verifyCheckoutOverview()` - Verify order summary
- `finishCheckout()` - Complete order
- `verifyOrderCompletionAndReturnHome()` - Verify order success

---

## 🔧 Creating New Steps

### Step 1: Identify Common Actions
- Group related actions (login, logout, search)
- Extract from existing test code
- Plan for reusability

### Step 2: Create Steps Class
```
src/test/java/com/example/steps/LoginSteps.java
src/test/java/com/example/steps/CartSteps.java
src/test/java/com/example/steps/CheckoutSteps.java
```

### Step 3: Implement Methods
- Add @Step annotations
- Use pageManager for page access
- Add logging
- Attach screenshots

### Step 4: Use in Tests
```java
LoginSteps loginSteps = new LoginSteps(browser.page(), pageManager);
CartSteps cartSteps = new CartSteps(browser.page(), pageManager);

@Test
public void testFlow() {
    loginSteps.login("user", "pass");
    cartSteps.addItem("Product");
}
```

---

## 🎬 Execution Example

### Code
```java
public class SauceDemoE2ETest extends BaseTest {
    private SauceDemoSteps steps;

    @BeforeMethod
    @Override
    public void setUp() {
        super.setUp();
        steps = new SauceDemoSteps(browser.page(), pageManager);
    }

    @Test
    public void completePurchaseFlow() {
        steps.launchSauceDemo("https://www.saucedemo.com");
        steps.login("user", "pass");
        steps.addAllItemsToCart();
        steps.proceedToCheckout();
    }
}
```

### Allure Report Shows
```
✓ Launch SauceDemo website
  └─ Screenshot: Launch SauceDemo - screenshot
  
✓ Login with username: user
  └─ Screenshot: Login - screenshot
  
✓ Add all items to cart
  └─ Screenshot: Add Items to Cart - screenshot
  
✓ Proceed to checkout
  └─ Screenshot: Proceed to Checkout - screenshot
```

---

## 🧪 Reusability Examples

### Example 1: Different Test, Same Steps
```java
// Test A: Complete Purchase
@Test
public void completePurchase() {
    steps.launchSauceDemo(url);
    steps.login(user, pass);
    steps.addAllItemsToCart();
    steps.proceedToCheckout();
    steps.finishCheckout();
}

// Test B: Partial Purchase (Reuses same steps)
@Test
public void abandonCart() {
    steps.launchSauceDemo(url);
    steps.login(user, pass);
    steps.addAllItemsToCart();
    // Stops here - different scenario, same steps
}

// Test C: Login Only (Reuses same steps)
@Test
public void testLoginOnly() {
    steps.launchSauceDemo(url);
    steps.login(user, pass);
    // Stops here - different scenario, same steps
}
```

---

## 📈 Scaling Your Tests

### With Steps Pattern
- Add new test classes
- Reuse existing steps
- Combine steps in new ways
- Easy to maintain

### Without Steps Pattern
- Duplicate code in every test
- Hard to maintain
- Difficult to add new tests
- Risk of inconsistencies

---

## ✨ Pro Tips

1. **Naming**: Use action verbs in method names
   - ✅ `loginWithValidCredentials()`
   - ❌ `login_with_valid_credentials()`

2. **Parameters**: Keep step parameters simple
   - ✅ `login(username, password)`
   - ❌ `login(User user, LoginConfig config, ...)`

3. **Logging**: Always log step execution
   - `log.info("Step: {}", "description")`

4. **Grouping**: Organize steps by feature
   - `LoginSteps`, `CartSteps`, `CheckoutSteps`

5. **Reuse**: Think of every step as potentially reusable
   - Make methods public and well-documented
   - Extract common patterns

6. **Screenshots**: Attach to important steps
   ```java
   byte[] screenshot = page.screenshot();
   AllureUtil.attachScreenshot("Step Name", screenshot);
   ```

---

## 📞 Need Help?

See [STEPS_PATTERN.md](STEPS_PATTERN.md) for detailed documentation
See [ARCHITECTURE.md](ARCHITECTURE.md) for framework architecture