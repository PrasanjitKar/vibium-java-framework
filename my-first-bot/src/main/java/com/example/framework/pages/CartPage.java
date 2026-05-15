package com.example.framework.pages;

import com.example.framework.base.BasePage;
import com.example.framework.pages.ObjRepository.CartPageObjRepository;
import com.vibium.Element;
import com.vibium.Page;

public class CartPage extends BasePage {

    public CartPage(Page page) {
        super(page);
    }

    public void removeFirstItem() {
        Element removeButton = page.find(CartPageObjRepository.REMOVE_BUTTON);
        if (removeButton != null) {
            removeButton.click();
        }
    }

    public void proceedToCheckout() {
        page.find(CartPageObjRepository.CHECKOUT_BUTTON).click();
    }
}