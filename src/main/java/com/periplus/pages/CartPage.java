package com.periplus.pages;

import org.openqa.selenium.By;

public class CartPage extends BasePage {

    private By bookNameActualResult = By.cssSelector(".row p a");
    private By quantityActualResult = By.className("input-number");
    private By removeButton = By.className("btn-cart-remove");
    private By emptyCartText = By.className("content");
    public String getBookNameActualResult() {
        return find( bookNameActualResult ).getText();
    }

    public int getQuantityActualResult() {
        return convertToInteger(find( quantityActualResult ).getAttribute("value"));
    }
    public void clickRemoveButton() {
        click( removeButton );
    }
    public String getEmptyStateText(){
        return find(emptyCartText).getText();
    }
}
