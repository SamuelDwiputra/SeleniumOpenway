package com.periplus.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage extends BasePage {

    private By signInButton = By.id("nav-signin-text");
    //why takes first on list when could just take first item right away
    private By product = By.cssSelector(".active .product-content h3 a");
    private By cartCount = By.id("cart_total");
    private By cartMenu = By.id("show-your-cart");
    private By addToCartButton = By.cssSelector(".active .product-action a.addtocart");


    public WebElement getProduct(){
        return find(product);

    }
    public String getbookNameFromHomePage(){
        return getProduct().getText();
    }

    public ProductPage navigateToProductPage() {
         click(product);
         return new ProductPage();
    }

    public SignInPage navigateToSignInPage() {
        click(signInButton);
        return new SignInPage();
    }

    public String getCartCount() {
        return find(cartCount).getText();
    }
    public void waitForCartCount(String cartCount) {
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(
                driver -> !getCartCount().equals(cartCount)
        );
    }
    public void hoverAddToCartButton(String cartCount) {
        new Actions(driver).moveToElement(getProduct()).perform();
        find(addToCartButton).click();
        waitForCartCount(cartCount);
    }

    public CartPage clickCartMenu(){
        click(cartMenu);
        return new CartPage();
    }






}
