# Vibium Java Automation Framework

This repository contains a scalable Vibium-based Java automation framework built with TestNG and Allure reporting, featuring a complete E2E test for SauceDemo.

## Recent Enhancements (Based on QA Architecture Review)

### 1. Browser Options Setup
- ✅ **Headless/Headed Mode**: Configurable via `browser.headless` property
- ✅ **Multi-Browser Support**: Support for chromium, firefox, webkit via `browser.type`
- ✅ **Window Size Configuration**: Removed hardcoded 1920x1080, now configurable

### 2. Page Manager Implementation
- ✅ **Singleton PageManager**: Thread-safe management of all page object instances
- ✅ **Lazy Loading**: Page objects created on-demand and cached
- ✅ **Type-Safe Retrieval**: Generic methods for getting page instances

### 3. Session Recording & Tracing
- ⚠️ **Status**: Placeholder implementation added
- **Current Limitation**: Vibium API doesn't currently expose recording/tracing methods
- **Future Implementation**: Will be activated when Vibium API supports these features
- **Configuration**: `recording.enabled` and `tracing.enabled` properties ready

### 4. Environment Configuration
- ✅ **Multi-Environment Support**: Separate config files (dev, prod, etc.)
- ✅ **Runtime Environment Selection**: Via `-Denv=dev` system property
- ✅ **Environment-Specific Properties**: Different settings per environment

### 5. Test Structure Improvements
- ✅ **Separated Test Steps**: @Step annotations instead of lambda functions
- ✅ **PageManager Integration**: Tests use PageManager for page objects
- ✅ **Enhanced Reporting**: Better Allure integration with step screenshots

### 6. Page Factory Pattern
- ✅ **Element Initialization**: Lazy initialization in page objects
- ✅ **Encapsulation**: Locators changed from public to protected/private
- ✅ **Simplified Implementation**: Vibium-compatible element accessors

## What is included

- `pom.xml` with dependencies for:
  - `com.vibium:vibium` (v26.3.18)
  - `org.testng:testng` (v7.4.0)
  - `io.qameta.allure:allure-testng` (v2.20.1)
  - `io.qameta.allure:allure-maven` (v2.12.0)
  - `org.slf4j:slf4j-api`
  - `ch.qos.logback:logback-classic`
- Parallel TestNG execution configured in `src/test/resources/testng.xml` (4 threads)
- Thread-safe browser management via `VibiumDriverManager`
- Page Object Model implementation with BasePage and specific page classes
- Custom TestNG listeners for failure logging, retry, and Allure attachments
- Retry analyzer for flaky test recovery (up to 2 retries)
- Environment-aware configuration via `ConfigReader`
- Properties-driven configuration via `config.properties`
- Logging via Logback with console and rolling file appenders
- Allure report generation from `target/allure-results`

## Configuration

### Default Configuration (config.properties)
```properties
env=default
base.url=https://www.saucedemo.com/
username=standard_user
password=secret_sauce
first.name=John
last.name=Doe
zip.code=12345

# Browser Configuration
browser.type=chromium
browser.headless=false
browser.width=1920
browser.height=1080

# Recording and Tracing (placeholders for future API support)
recording.enabled=false
recording.path=target/recordings/
tracing.enabled=false
tracing.path=target/traces/
```

### Environment-Specific Configuration
- `config-dev.properties`: Development with recording/tracing enabled
- `config-prod.properties`: Production with headless mode

## Usage

### Running Tests
```bash
# Default environment
mvn test

# Development environment (with recording/tracing)
mvn test -Denv=dev

# Production environment (headless)
mvn test -Denv=prod

# Custom browser options
mvn test -Dbrowser.headless=true -Dbrowser.type=firefox
```

## Project structure

```
my-first-bot/
├── pom.xml
├── README.md
├── src/main/java/com/example/framework/
│   ├── base/BasePage.java              # Enhanced with common methods
│   ├── driver/VibiumDriverManager.java # Browser options & recording/tracing
│   ├── manager/PageManager.java        # NEW: Page object management
│   ├── pages/                          # Page Factory pattern implementation
│   │   ├── LoginPage.java
│   │   ├── DashboardPage.java
│   │   ├── CartPage.java
│   │   ├── CheckoutInfoPage.java
│   │   └── CheckoutOverviewPage.java
│   └── utils/
│       ├── AllureUtil.java
│       ├── ConfigReader.java
│       ├── DebugUtil.java
│       └── LoggerUtil.java
├── src/main/resources/
│   ├── config.properties
│   ├── config-dev.properties     # NEW: Development config
│   ├── config-prod.properties    # NEW: Production config
│   └── logback.xml
├── src/test/java/com/example/framework/
│   ├── base/BaseTest.java        # Enhanced with PageManager integration
│   └── listeners/
│       ├── RetryAnalyzer.java
│       └── TestListener.java
└── src/test/java/com/example/tests/
    └── SauceDemoE2ETest.java     # Refactored with @Step annotations
```

## Key Features

- **Thread-Safe**: All components designed for parallel execution
- **Configurable**: Extensive browser and environment options
- **Maintainable**: Page Factory pattern with proper encapsulation
- **Observable**: Recording and tracing for debugging
- **Environment-Aware**: Different configurations for dev/prod
- **Reporting**: Enhanced Allure reporting with step-by-step screenshots
│       ├── RetryTransformer.java
│       └── TestListener.java
├── src/test/java/com/example/tests/SauceDemoE2ETest.java
├── src/test/resources/testng.xml
└── target/
```

## Features

- **Page Object Model**: Clean separation of page logic with reusable components
- **Parallel Execution**: Tests run in parallel with thread-safe browser instances
- **Retry Mechanism**: Automatic retry for failed tests with configurable attempts
- **Allure Reporting**: Detailed test reports with screenshots, steps, and attachments
- **Environment Configuration**: Support for multiple environments via properties files
- **Logging**: Comprehensive logging with different levels and appenders
- **Failure Handling**: Screenshots and logs attached to failed tests

## Running the Tests

### Prerequisites
- Java 17+
- Maven 3.6+

### Execute Tests
```bash
mvn clean test
```

### Generate Allure Report
```bash
mvn allure:report
```

### View Allure Report
```bash
mvn allure:serve
```

## SauceDemo E2E Test

The framework includes a comprehensive end-to-end test for SauceDemo that covers:

1. **Launch Website**: Navigate to SauceDemo
2. **Login**: Authenticate with valid credentials
3. **Dashboard Verification**: Confirm successful login
4. **Product Sorting**: Sort products by price (low to high)
5. **Add to Cart**: Add all available products to cart
6. **Cart Management**: Navigate to cart and remove one item
7. **Checkout Process**: Proceed to checkout
8. **Checkout Information**: Fill in customer details
9. **Order Review**: Verify checkout overview
10. **Order Completion**: Finish the purchase
11. **Return to Dashboard**: Navigate back to products page

The test uses market-standard practices:
- Page Object Model for maintainable code
- @Step annotations for detailed Allure reporting
- Assertions at each critical step
- Proper error handling and logging
- Thread-safe execution for parallel runs

## Configuration

Update `src/main/resources/config.properties` for different environments:

```properties
env=default
base.url=https://www.saucedemo.com/
username=standard_user
password=secret_sauce
first.name=John
last.name=Doe
zip.code=12345
```

## Extending the Framework

To add new tests:
1. Create page objects in `src/main/java/com/example/framework/pages/`
2. Extend `BaseTest` for new test classes
3. Update `testng.xml` with new test classes
4. Configure properties in `config.properties`

## Best Practices Implemented

- **Thread Safety**: Browser instances managed per thread
- **Wait Strategies**: Implicit waits via Vibium's built-in mechanisms
- **Error Recovery**: Retry logic for transient failures
- **Reporting**: Comprehensive test documentation with Allure
- **Configuration Management**: Environment-specific settings
- **Logging**: Structured logging for debugging and monitoring

## How it works

1. `VibiumDriverManager` creates a thread-local `Browser` instance.
2. `BaseTest` starts the browser before each test and closes it after each test.
3. `ExamplePage` uses `BasePage` helpers to navigate and interact with the page.
4. `ConfigReader` reads runtime values from `config.properties`.
5. TestNG runs tests in parallel according to `testng.xml`.
6. Allure captures test metadata and results during execution.

## Run tests

```bash
mvn clean test
```

This executes the TestNG suite and writes test result files to `target/allure-results`.

## Generate the Allure report

```bash
mvn allure:report
```

Generated report location:

- `target/allure-report`

## View the Allure report locally

```bash
mvn allure:serve
```

The command starts a local web server and opens the report UI in your browser.

## Debugging features

- `DebugUtil.waitForDebugger(int seconds)` can be used to pause execution for debugging.
- Log output is captured by Logback and written to `logs/application.log`.

## Configuration

`src/main/resources/config.properties` contains environment values such as:

```properties
base.url=https://example.com
```

Change this value to run tests against a different website.

You can also switch environments by setting the `env` system property, for example:

```bash
mvn clean test -Denv=qa
```

This will load `config-qa.properties` if it exists.

## Notes

- The framework is designed for scalability and maintainability.
- Browser instances are managed per thread using `ThreadLocal`.
- Test code remains focused on verification logic while framework utilities handle setup, teardown, logging, and config.

## Next improvements

- Add a TestNG retry listener for flaky test recovery.
- Add screenshot capture on failure in a listener.
- Add more page objects and test cases.
- Add environment profiles for staging/production.
