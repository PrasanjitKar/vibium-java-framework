package com.example.framework.pages;

import com.example.framework.base.BasePage;
import com.example.framework.pages.ObjRepository.CheckoutInfoPageObjRepository;
import com.vibium.Page;

public class CheckoutInfoPage extends BasePage {

    public CheckoutInfoPage(Page page) {
        super(page);
    }

    public void fillCheckoutInfo(String firstName, String lastName, String zipCode) {
        page.find(CheckoutInfoPageObjRepository.FIRST_NAME_FIELD).type(firstName);
        page.find(CheckoutInfoPageObjRepository.LAST_NAME_FIELD).type(lastName);
        page.find(CheckoutInfoPageObjRepository.POSTAL_CODE_FIELD).type(zipCode);
        page.find(CheckoutInfoPageObjRepository.CONTINUE_BUTTON).click();
    }
}