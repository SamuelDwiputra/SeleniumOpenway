package com.periplus.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

//parent all pages
public class BasePage {

    public static WebDriver driver;

    public By preloader = By.className("preloader");

    public void setDriver(WebDriver driver) {
        BasePage.driver = driver;
    }

    //increase readability
    protected WebElement find(By locator) {
        return driver.findElement(locator);
    }
    protected void set(By locator, String text) {
        find(locator).clear(); // apus previous data
        find(locator).sendKeys(text); // replace
    }

    protected void click(By locator) {
        find(locator).click();
    }

    public void waitForLoading(WebDriver driver){

       WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("preloader")));

            wait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("preloader")));
        }catch (Exception e){

        }
    }

    public Integer convertToInteger(String value){
        return Integer.parseInt(value);
    }

}

