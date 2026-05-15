package com.example.framework.pages;

import com.example.framework.base.BasePage;
import com.example.framework.pages.ObjRepository.CheckoutOverviewPageObjRepository;
import com.vibium.Page;

public class CheckoutOverviewPage extends BasePage {

    public CheckoutOverviewPage(Page page) {
        super(page);
    }

    public void finishCheckout() {
        page.find(CheckoutOverviewPageObjRepository.FINISH_BUTTON).click();
    }

    public boolean isOrderComplete() {
        return page.find(CheckoutOverviewPageObjRepository.COMPLETE_HEADER) != null;
    }

    public void backToHome() {
        page.find(CheckoutOverviewPageObjRepository.BACK_HOME_BUTTON).click();
    }
}