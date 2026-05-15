# Test Automation Framework Architecture

## Separation of Concerns - Test Steps Pattern

```
┌─────────────────────────────────────────────────────────────────────┐
│                    Test Automation Framework                        │
└─────────────────────────────────────────────────────────────────────┘

LAYER 1: TEST CLASSES (Test Scenarios)
┌─────────────────────────────────────────────────────────────────────┐
│                                                                     │
│  ┌─────────────────────┐  ┌──────────────────┐  ┌──────────────┐  │
│  │ SauceDemoE2ETest    │  │ PartialPurchase  │  │  AnotherTest │  │
│  │                     │  │     FlowTest     │  │              │  │
│  │ Test Scenarios      │  │ Test Scenarios   │  │ Test Scenarios│  │
│  └──────────┬──────────┘  └────────┬─────────┘  └──────┬───────┘  │
│             │                      │                   │           │
│             └──────────────────────┼───────────────────┘           │
│                                    │                               │
└────────────────────────────────────┼───────────────────────────────┘
                                     │
                                     ↓
LAYER 2: STEP CLASSES (Reusable Test Steps)
┌─────────────────────────────────────────────────────────────────────┐
│                                                                     │
│  ┌──────────────────────────────────────────────────────────────┐  │
│  │         SauceDemoSteps (Reusable Steps)                      │  │
│  ├──────────────────────────────────────────────────────────────┤  │
│  │  + launchSauceDemo()                                         │  │
│  │  + login()                                                   │  │
│  │  + verifyDashboardDisplayed()                                │  │
│  │  + sortProductsLowToHigh()                                   │  │
│  │  + addAllItemsToCart()                                       │  │
│  │  + navigateToCartAndRemoveItem()                             │  │
│  │  + proceedToCheckout()                                       │  │
│  │  + fillCheckoutInformation()                                 │  │
│  │  + verifyCheckoutOverview()                                  │  │
│  │  + finishCheckout()                                          │  │
│  │  + verifyOrderCompletionAndReturnHome()                      │  │
│  └──────────────────┬──────────────────────────────────────────┘  │
│                     │                                              │
│  ┌──────────────────┘                                              │
│  │                                                                 │
│  ├─ (Future) LoginSteps                                            │
│  ├─ (Future) CartSteps                                             │
│  ├─ (Future) CheckoutSteps                                         │
│  └─ (Future) ProductSteps                                          │
│                                                                     │
└──────────────────────────────────────────┬──────────────────────────┘
                                           │
                                           ↓
LAYER 3: PAGE OBJECTS (Page Interactions)
┌─────────────────────────────────────────────────────────────────────┐
│                                                                     │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐             │
│  │ LoginPage    │  │ DashboardPage│  │  CartPage    │  ...        │
│  │              │  │              │  │              │             │
│  │ + login()    │  │ + sortBy()   │  │ + remove()   │             │
│  │ + verify()   │  │ + add()      │  │ + proceed()  │             │
│  └──────────────┘  └──────────────┘  └──────────────┘             │
│         │                  │                  │                     │
└─────────┼──────────────────┼──────────────────┼─────────────────────┘
          │                  │                  │
          └──────────────────┼──────────────────┘
                             │
                             ↓
LAYER 4: BROWSER/VIBIUM (Automation Driver)
┌─────────────────────────────────────────────────────────────────────┐
│                      Vibium Browser Instance                        │
│                      (Controlled by VibiumDriverManager)            │
└─────────────────────────────────────────────────────────────────────┘
```

## Data Flow Example: Complete Purchase Flow

```
Test Class: SauceDemoE2ETest
    │
    └─→ completePurchaseFlow()
         │
         ├─→ sauceDemoSteps.launchSauceDemo(url)
         │    └─→ page.go(url)
         │
         ├─→ sauceDemoSteps.login(username, password)
         │    └─→ LoginPage.login()
         │         └─→ page.find(selector).type()
         │
         ├─→ sauceDemoSteps.verifyDashboardDisplayed()
         │    └─→ LoginPage.isDashboardDisplayed()
         │         └─→ page.find(selector)
         │
         ├─→ sauceDemoSteps.sortProductsLowToHigh()
         │    └─→ DashboardPage.sortByPriceLowToHigh()
         │         └─→ page.find(selector).selectOption()
         │
         └─→ ... more steps ...
```

## Code Reuse Scenarios

### Scenario 1: Complete Purchase (SauceDemoE2ETest)
```
Launch → Login → Dashboard → Sort → Add Items → Remove Item 
→ Checkout → Fill Info → Review → Finish → Verify Complete
```

### Scenario 2: Partial Purchase (PartialPurchaseFlowTest)
```
Launch → Login → Dashboard → Sort → Add Items → Remove Item
(Stop here - reuses same steps as above but different flow)
```

### Scenario 3: Login Only Test (PartialPurchaseFlowTest)
```
Launch → Login → Dashboard Verify
(Reuses first 3 steps from complete flow)
```

## Comparison: Before vs After

### ❌ BEFORE: All in One Test Class
```
SauceDemoE2ETest.java (1 file, 140+ lines)
├── completePurchaseFlow() [test method]
├── launchSauceDemo() [private]
├── login() [private]
├── verifyDashboardDisplayed() [private]
├── sortProductsLowToHigh() [private]
├── addAllItemsToCart() [private]
├── navigateToCartAndRemoveItem() [private]
├── proceedToCheckout() [private]
├── fillCheckoutInformation() [private]
├── verifyCheckoutOverview() [private]
├── finishCheckout() [private]
├── verifyOrderCompletionAndReturnHome() [private]
└── attachStepScreenshot() [private]

Problems:
- Steps cannot be reused in other tests
- Large test class with many private methods
- Code duplication if another test needs same steps
```

### ✅ AFTER: Separated Steps Pattern
```
SauceDemoE2ETest.java (3 files, 50 lines each)
├── completePurchaseFlow() [test method using steps]

SauceDemoSteps.java (11 reusable public methods)
├── launchSauceDemo()
├── login()
├── verifyDashboardDisplayed()
├── sortProductsLowToHigh()
├── addAllItemsToCart()
├── navigateToCartAndRemoveItem()
├── proceedToCheckout()
├── fillCheckoutInformation()
├── verifyCheckoutOverview()
├── finishCheckout()
└── verifyOrderCompletionAndReturnHome()

PartialPurchaseFlowTest.java
├── partialPurchaseFlow() [test method reusing SauceDemoSteps]
└── loginOnlyTest() [test method reusing SauceDemoSteps]

Benefits:
✓ Steps are reusable across all test classes
✓ Cleaner test classes (focus on scenarios)
✓ No code duplication
✓ Easy to maintain and extend
✓ Better organized and scalable
```

## File Organization

```
my-first-bot/
├── src/
│   ├── main/java/com/example/framework/
│   │   ├── base/
│   │   │   ├── BasePage.java
│   │   │   └── BaseTest.java
│   │   ├── driver/
│   │   │   └── VibiumDriverManager.java
│   │   ├── manager/
│   │   │   └── PageManager.java
│   │   ├── pages/
│   │   │   ├── LoginPage.java
│   │   │   ├── DashboardPage.java
│   │   │   ├── CartPage.java
│   │   │   ├── CheckoutInfoPage.java
│   │   │   └── CheckoutOverviewPage.java
│   │   └── utils/
│   │       ├── ConfigReader.java
│   │       ├── AllureUtil.java
│   │       └── LoggerUtil.java
│   │
│   └── test/java/com/example/
│       ├── tests/                     ← Test Classes
│       │   ├── SauceDemoE2ETest.java
│       │   └── PartialPurchaseFlowTest.java
│       │
│       ├── steps/                     ← NEW: Step Classes
│       │   ├── SauceDemoSteps.java
│       │   ├── LoginSteps.java (future)
│       │   ├── CartSteps.java (future)
│       │   └── CheckoutSteps.java (future)
│       │
│       └── framework/
│           ├── base/
│           │   └── BaseTest.java
│           └── listeners/
│               └── TestListener.java
│
└── Documentation/
    ├── README.md
    └── STEPS_PATTERN.md (this file)
```

## Step Execution Flow

```
┌─────────────────────────────────────────┐
│  Test Method Execution                  │
└──────────────┬──────────────────────────┘
               │
               ↓
┌─────────────────────────────────────────┐
│  Step 1: @Step annotation triggered     │
│  Step logged in Allure                  │
└──────────────┬──────────────────────────┘
               │
               ↓
┌─────────────────────────────────────────┐
│  Step 2: Page object interaction        │
│  Page.find().type() / click() / etc      │
└──────────────┬──────────────────────────┘
               │
               ↓
┌─────────────────────────────────────────┐
│  Step 3: Assertion/Verification         │
│  Assert.assertTrue() / custom verify    │
└──────────────┬──────────────────────────┘
               │
               ↓
┌─────────────────────────────────────────┐
│  Step 4: Screenshot Attachment          │
│  AllureUtil.attachScreenshot()          │
└──────────────┬──────────────────────────┘
               │
               ↓
┌─────────────────────────────────────────┐
│  Step Completed                         │
│  Ready for next step                    │
└─────────────────────────────────────────┘
```

## Testing Strategy

### Test 1: Complete Purchase Flow
- Tests full happy path from login to order completion
- Uses all 11 steps in sequence
- Verifies entire user journey

### Test 2: Partial Purchase Flow
- Tests user adds items but abandons cart
- Reuses steps 1-6
- Verifies partial user journey

### Test 3: Login Only
- Tests login functionality
- Reuses steps 1-3
- Verifies authentication

### Future Tests (can reuse same steps)
- Multi-product operations
- Cart modifications
- Different payment methods
- Different user roles
- Error scenarios
- Edge cases