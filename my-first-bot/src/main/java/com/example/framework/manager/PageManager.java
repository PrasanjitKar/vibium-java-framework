package com.example.framework.manager;

import com.example.framework.pages.*;
import com.vibium.Page;

import java.util.HashMap;
import java.util.Map;

/**
 * Page Manager to handle all page object instances
 * Implements Singleton pattern for thread-safe page management
 */
public class PageManager {
    private static final ThreadLocal<PageManager> INSTANCE = new ThreadLocal<>();
    private final Map<String, Object> pages = new HashMap<>();
    private final Page page;

    private PageManager(Page page) {
        this.page = page;
    }

    public static PageManager getInstance(Page page) {
        if (INSTANCE.get() == null) {
            INSTANCE.set(new PageManager(page));
        }
        return INSTANCE.get();
    }

    public static void reset() {
        INSTANCE.remove();
    }

    @SuppressWarnings("unchecked")
    public <T> T getPage(Class<T> pageClass) {
        String key = pageClass.getSimpleName();
        if (!pages.containsKey(key)) {
            try {
                T pageInstance = pageClass.getConstructor(Page.class).newInstance(page);
                pages.put(key, pageInstance);
            } catch (Exception e) {
                throw new RuntimeException("Failed to create page instance for: " + pageClass.getName(), e);
            }
        }
        return (T) pages.get(key);
    }

    // Convenience methods for commonly used pages
    public LoginPage getLoginPage() {
        return getPage(LoginPage.class);
    }

    public DashboardPage getDashboardPage() {
        return getPage(DashboardPage.class);
    }

    public CartPage getCartPage() {
        return getPage(CartPage.class);
    }

    public CheckoutInfoPage getCheckoutInfoPage() {
        return getPage(CheckoutInfoPage.class);
    }

    public CheckoutOverviewPage getCheckoutOverviewPage() {
        return getPage(CheckoutOverviewPage.class);
    }
}