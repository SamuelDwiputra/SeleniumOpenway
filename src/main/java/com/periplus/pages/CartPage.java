package com.periplus.pages;

import org.openqa.selenium.By;

public class CartPage extends BasePage {

    private By bookNameActualResult = By.cssSelector(".row p a");
    private By quantityActualResult = By.className("input-number");

    public String getBookNameActualResult() {
        return find( bookNameActualResult ).getText();
    }

    public int getQuantityActualResult() {
        return convertToInteger(find( quantityActualResult ).getAttribute("value"));
    }
}
