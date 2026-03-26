package com.periplus.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProductPage extends BasePage {

    private By bookName = By.tagName("h2");
    private By bookQuantity = By.className("input-number");
    private By addToCartButton = By.className("btn-add-to-cart");
    private By cartMenu = By.id("show-your-cart");

    public By modal = By.className("modal-body");

    public String getBookNameFromProductPage() {
        return find( bookName ).getText();
    }
    public String getBookQuantityFromProductPage() {
        return find( bookQuantity ).getAttribute("value");
    }
    public void  clickAddToCartButton() {
        click( addToCartButton );
    }

    public CartPage clickCartMenuButton(){
        click( cartMenu );
        return new CartPage();
    }



    public void waitForModal(WebDriver driver){
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(
                ExpectedConditions.visibilityOfElementLocated(By.className("modal-body"))
        );
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(
                ExpectedConditions.invisibilityOfElementLocated(By.className("modal-body"))
        );

    }

}
