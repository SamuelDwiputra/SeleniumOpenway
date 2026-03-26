package Periplus;

import com.periplus.pages.CartPage;
import com.periplus.pages.ProductPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SC_010 extends BaseTest{
    protected ProductPage productPage;
    protected CartPage cartPage;
    @Test
    public void removeProductFromCart() {
        accountPage.clickHomeButton();
        //now in home page
        basePage.waitForLoading(driver);
        productPage = homePage.navigateToProductPage();
        basePage.waitForLoading(driver);
        String bookName = productPage.getBookNameFromProductPage();
        String quantity = productPage.getBookQuantityStringFromProductPage();
        productPage.clickAddToCartButton();
        productPage.waitForModal(driver);
        cartPage = productPage.clickCartMenuButton();
        //now in cart page
        basePage.waitForLoading(driver);
        cartPage.clickRemoveButton();
        basePage.waitForLoading(driver);
        Assert.assertEquals(cartPage.getEmptyStateText(),"Your shopping cart is empty");
    }
}
