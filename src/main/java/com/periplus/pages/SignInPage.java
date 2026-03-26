package com.periplus.pages;

import org.openqa.selenium.By;

public class SignInPage extends BasePage {

    private By emailField = By.name("email");
    private By passwordField = By.name("password");
    private By loginButton = By.id("button-login");

    public void setEmailField(String email) {
        set(emailField, email);
    }

    public void setPasswordField(String password) {
        set(passwordField, password);
    }

    //transition method, return type don't set to void, but what the next page returns
    public AccountPage clickLoginButton() {
        click(loginButton);
        return new AccountPage();
    }

    public AccountPage logIntoPeriplusAccount(String email, String password) {
        setEmailField(email);
        setPasswordField(password);
        return clickLoginButton();
    }


}
