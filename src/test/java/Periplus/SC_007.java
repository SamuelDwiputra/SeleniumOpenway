package Periplus;

import com.periplus.pages.BasePage;
import com.periplus.pages.CartPage;
import com.periplus.pages.ProductPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SC_007 extends BaseTest {
    protected CartPage cartPage;
    @Test
    public void addNewItemWhichArePreviouslyAddedFromHover() {
        accountPage.clickHomeButton();
        //now in home page
        basePage.waitForLoading(driver);
        //get name and cart count before adding to cart
        String bookName = homePage.getbookNameFromHomePage();
        var cartCount = homePage.getCartCount();
        int intCartCount = basePage.convertToInteger(cartCount);
        homePage.hoverAddToCartButton(cartCount);
        cartPage = homePage.clickCartMenu();
        basePage.waitForLoading(driver);
        //now in cart page
        Assert.assertEquals(cartPage.getBookNameActualResult(), bookName);
        Assert.assertEquals(cartPage.getQuantityActualResult(), intCartCount + 1);

    }
}
