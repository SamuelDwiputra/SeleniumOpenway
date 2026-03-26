package com.periplus.pages;

import org.openqa.selenium.By;

public class AccountPage extends BasePage {

    private By homeButton = By.cssSelector(".logo a");

    public HomePage clickHomeButton() {
        click(homeButton);
        return new HomePage();
    }

}
