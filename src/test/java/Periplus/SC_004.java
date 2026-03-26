package Periplus;

import com.periplus.pages.CartPage;
import com.periplus.pages.ProductPage;
import org.openqa.selenium.Alert;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SC_004 extends BaseTest{
    protected ProductPage productPage;
    protected CartPage cartPage;
    @Test
    public void addNewItemFromItemPageAboveMaximumAmount(){
        accountPage.clickHomeButton();
        //now in home page
        basePage.waitForLoading(driver);
        productPage = homePage.navigateToProductPage();
        basePage.waitForLoading(driver);
        String bookName = productPage.getBookNameFromProductPage();
        WebElement bookQuantity = productPage.getBookQuantityWebElement();
        //change qty below minimum
        int aboveMax = productPage.checkMaximumQty() + 1;
        productPage.setQuantity(driver, String.valueOf(aboveMax));
//        productPage.clickAddToCartButton(); -> alert shows up before so no need to click add
        Alert alert = driver.switchTo().alert();
        String alertText = alert.getText();

        Assert.assertEquals(alertText, "Sorry, the maximum value was reached");


    }
}
