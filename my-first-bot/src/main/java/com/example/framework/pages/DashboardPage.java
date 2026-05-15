package com.example.framework.pages;

import com.example.framework.base.BasePage;
import com.example.framework.pages.ObjRepository.DashboardPageObjRepository;
import com.vibium.Element;
import com.vibium.Page;
import com.vibium.types.FindOptions;

public class DashboardPage extends BasePage {

    // Page Factory elements
    private Element sortContainer;
    private Element cartLink;

    public DashboardPage(Page page) {
        super(page);
        initializeElements();
    }

    private void initializeElements() {
        // Initialize elements when needed
    }

    public void sortByPriceLowToHigh() {
        try {
            Element sortElement = getSortContainer();
            sortElement.selectOption("lohi");
            page.sleep(1000);
            System.out.println("✓ Products sorted by price: Low to High");
        } catch (Exception e) {
            System.out.println("⚠ Could not find sort dropdown, continuing...");
            page.sleep(1000);
        }
    }

    public void addAllItemsToCart() {
        for (Element button : page.findAll(DashboardPageObjRepository.ADD_TO_CART_BUTTONS)) {
            button.click();
        }
    }

    public void goToCart() {
        getCartLink().click();
    }

    // Page Factory getters
    protected Element getSortContainer() {
        if (sortContainer == null) {
            sortContainer = page.find("select[data-test='product-sort-container']",
                new FindOptions().timeout(5000));
        }
        return sortContainer;
    }

    protected Element getCartLink() {
        if (cartLink == null) {
            cartLink = page.find(DashboardPageObjRepository.CART_LINK);
        }
        return cartLink;
    }
}