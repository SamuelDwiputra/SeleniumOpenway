package Periplus;

import com.periplus.pages.CartPage;
import com.periplus.pages.ProductPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SC_005 extends BaseTest{
    protected CartPage cartPage;
    protected ProductPage productPage;
    @Test
    public void addNewItemFromItemPageDecimalAmount(){
        accountPage.clickHomeButton();
        //now in home page
        basePage.waitForLoading(driver);
        productPage = homePage.navigateToProductPage();
        basePage.waitForLoading(driver);
        String bookName = productPage.getBookNameFromProductPage();
        productPage.setQuantity(driver, "1.9");
//        int quantity = productPage.convertToInteger(productPage.getBookQuantityStringFromProductPage());
        productPage.clickAddToCartButton();
        productPage.waitForModal(driver);
        //now in cart page
        cartPage = productPage.clickCartMenuButton();
        cartPage.getBookNameActualResult();
        cartPage.getQuantityActualResult();
        Assert.assertEquals(cartPage.getBookNameActualResult(),bookName);
        Assert.assertEquals(cartPage.getQuantityActualResult(), 1);

    }
}
