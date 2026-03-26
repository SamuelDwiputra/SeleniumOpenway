package Periplus;

import com.periplus.pages.CartPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SC_008 extends BaseTest {
 protected CartPage cartPage;
    @Test
    public void cartEmptyState()
    {
        cartPage = homePage.clickCartMenu();
        basePage.waitForLoading(driver);
        //now in cart page
        Assert.assertEquals(cartPage.getEmptyStateText(),"Your shopping cart is empty");
    }
}
