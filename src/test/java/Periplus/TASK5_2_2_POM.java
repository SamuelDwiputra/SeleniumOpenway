package Periplus;

import com.periplus.pages.CartPage;
import com.periplus.pages.ProductPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TASK5_2_2_POM extends BaseTest {
    protected ProductPage productPage;
    protected CartPage cartPage;
    @Test
    public void addNewItemToCartFromItemPage(){
        //now in home page
       basePage.waitForLoading(driver);
       productPage = homePage.navigateToProductPage();
       basePage.waitForLoading(driver);
       String bookName = productPage.getBookNameFromProductPage();
       String quantity = productPage.getBookQuantityFromProductPage();
       productPage.clickAddToCartButton();
       productPage.waitForModal(driver);
       cartPage = productPage.clickCartMenuButton();
       cartPage.getBookNameActualResult();
       cartPage.getQuantityActualResult();
        Assert.assertEquals(cartPage.getBookNameActualResult(),bookName);
        Assert.assertEquals(cartPage.getQuantityActualResult(), quantity);
    }
}
