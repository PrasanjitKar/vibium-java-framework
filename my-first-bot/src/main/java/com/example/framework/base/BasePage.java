package com.example.framework.base;

import com.vibium.Element;
import com.vibium.Page;
import com.vibium.types.FindOptions;

public abstract class BasePage {
    protected final Page page;

    protected BasePage(Page page) {
        this.page = page;
    }

    public void navigateTo(String url) {
        page.go(url);
    }

    public String getPageTitle() {
        return page.title();
    }

    public String getCurrentUrl() {
        return page.url();
    }

    public byte[] takeScreenshot() {
        return page.screenshot();
    }

    public void waitForPageLoad() {
        page.waitForLoad();
    }

    public void waitForElementVisible(String selector) {
        page.waitFor(selector).isVisible();
    }

    public void waitForElementVisible(String selector, int timeoutMs) {
        page.waitFor(selector, new FindOptions().timeout(timeoutMs)).isVisible();
    }

    public void waitForElementClickable(String selector) {
        page.waitFor(selector).isEnabled();
    }

    public boolean isElementPresent(String selector) {
        return page.find(selector).isVisible();
    }

    public void scrollToElement(String selector) {
        Element element = page.find(selector);
        if (element != null) {
            page.sleep(500);
            element.scrollIntoView();
        }
    }

    public void refreshPage() {
        page.reload();
    }

    protected Element findElement(String selector) {
        return page.find(selector);
    }

    protected void clickElement(String selector) {
        Element element = findElement(selector);
        if (element != null) {
            element.click();
        }
    }

    protected void typeText(String selector, String text) {
        Element element = findElement(selector);
        if (element != null) {
            element.clear();
            element.type(text);
        }
    }

    protected String getElementText(String selector) {
        Element element = findElement(selector);
        return element != null ? element.text() : null;
    }
}