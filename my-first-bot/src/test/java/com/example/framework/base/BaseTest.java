package com.example.framework.base;

import com.example.framework.driver.VibiumDriverManager;
import com.example.framework.manager.PageManager;
import com.example.framework.utils.ConfigReader;
import com.example.framework.utils.LoggerUtil;
import com.vibium.Browser;
import org.slf4j.Logger;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public abstract class BaseTest {
    protected Browser browser;
    protected PageManager pageManager;
    protected final Logger log = LoggerUtil.getLogger(getClass());

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        browser = VibiumDriverManager.getBrowser();
        pageManager = PageManager.getInstance(browser.page());

        // Note: Recording and tracing features are placeholders
        // They will be implemented when Vibium API supports them
        // if (Boolean.parseBoolean(ConfigReader.get("recording.enabled", "false"))) {
        //     log.info("Recording feature not yet available in Vibium API");
        // }

        // if (Boolean.parseBoolean(ConfigReader.get("tracing.enabled", "false"))) {
        //     log.info("Tracing feature not yet available in Vibium API");
        // }

        log.info("Browser started for test: {}", getClass().getSimpleName());
    }

    protected String getBaseUrl() {
        return ConfigReader.get("base.url");
    }

    public Browser getBrowser() {
        return browser;
    }

    public PageManager getPageManager() {
        return pageManager;
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        // Note: Recording and tracing stop features are placeholders
        if (Boolean.parseBoolean(ConfigReader.get("recording.enabled", "false"))) {
            log.info("Recording stop feature not yet available in Vibium API");
        }

        if (Boolean.parseBoolean(ConfigReader.get("tracing.enabled", "false"))) {
            log.info("Tracing stop feature not yet available in Vibium API");
        }

        // Reset page manager
        PageManager.reset();

        // Close browser
        VibiumDriverManager.closeBrowser();
        log.info("Browser stopped for test: {}", getClass().getSimpleName());
    }
}