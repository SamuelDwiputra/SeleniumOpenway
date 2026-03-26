package com.periplus.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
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
    public String getBookQuantityStringFromProductPage() {
        return find( bookQuantity ).getAttribute("value");
    }
    public WebElement getBookQuantityWebElement() {
        return find( bookQuantity );
    }

    public void  clickAddToCartButton() {
        click( addToCartButton );
    }

    public CartPage clickCartMenuButton(){
        click( cartMenu );
        return new CartPage();
    }

// ini keubah value ke 0 tapi ttp ke add to cart, no show alert
//    public void setQuantity(WebDriver driver, WebElement element, String attName, String attValue) {
//        JavascriptExecutor js = (JavascriptExecutor) driver;
//        js.executeScript(
//                "arguments[0].setAttribute(arguments[1], arguments[2]);",
//                element,
//                attName,
//                attValue
//        );
//    }
//this malah show alert maximum was reached?? 
//    public void setQuantity(){
////        set(bookQuantity,"0");
//      //  getBookQuantityWebElement().sendKeys("0");
//    }
public void setQuantity(WebDriver driver, String qty){
            WebElement input = find(bookQuantity);
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript(
            "arguments[0].value = arguments[1]; $(arguments[0]).change();", input, qty);
        }
    public int checkMinimumQty(){
        return convertToInteger(find( bookQuantity ).getAttribute("data-min"));
    }
    public int checkMaximumQty(){
        return convertToInteger(find( bookQuantity ).getAttribute("data-max"));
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
