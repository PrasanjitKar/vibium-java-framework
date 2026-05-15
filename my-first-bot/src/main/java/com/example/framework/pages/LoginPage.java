package com.example.framework.pages;

import com.example.framework.base.BasePage;
import com.example.framework.pages.ObjRepository.LoginPageObjRepository;
import com.vibium.Element;
import com.vibium.Page;

public class LoginPage extends BasePage {

    public LoginPage(Page page) {
        super(page);
    }

    public void login(String username, String password) {
        getUsernameField().type(username);
        getPasswordField().type(password);
        getLoginButton().click();
    }

    public boolean isDashboardDisplayed() {
        return getDashboardContainer() != null;
    }

    protected Element getUsernameField() {
        return page.find(LoginPageObjRepository.USERNAME_FIELD);
    }

    protected Element getPasswordField() {
        return page.find(LoginPageObjRepository.PASSWORD_FIELD);
    }

    protected Element getLoginButton() {
        return page.find(LoginPageObjRepository.LOGIN_BUTTON);
    }

    protected Element getDashboardContainer() {
        return page.find(LoginPageObjRepository.DASHBOARD_CONTAINER);
    }
}