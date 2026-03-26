package Periplus;

import com.periplus.pages.CartPage;
import com.periplus.pages.ProductPage;
import org.openqa.selenium.Alert;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SC_003 extends BaseTest{
    protected ProductPage productPage;
    protected CartPage cartPage;
    @Test
    public void addNewItemFromItemPageBelowMinimumAmount(){
        accountPage.clickHomeButton();
        //now in home page
        basePage.waitForLoading(driver);
        productPage = homePage.navigateToProductPage();
        basePage.waitForLoading(driver);
        String bookName = productPage.getBookNameFromProductPage();
        WebElement bookQuantity = productPage.getBookQuantityWebElement();
        //change qty below minimum
        int belowMin = productPage.checkMinimumQty() - 1;
//        productPage.setQuantity(driver,bookQuantity,"value",(String.valueOf(belowMin)) );
        productPage.setQuantity(driver, String.valueOf(belowMin));
//        productPage.clickAddToCartButton(); -> alert shows up before so no need to click add
        Alert alert = driver.switchTo().alert();
        String alertText = alert.getText();

        Assert.assertEquals(alertText, "Sorry, the minimum value was reached");


    }
}
