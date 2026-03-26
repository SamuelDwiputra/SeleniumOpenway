package Periplus;

import com.periplus.pages.CartPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SC_009 extends BaseTest{
    protected CartPage cartPage;
    @Test
    public void viewPreviouslyAddedItem(){
        cartPage = homePage.clickCartMenu();
        basePage.waitForLoading(driver);
        //now in cart page
        Assert.assertEquals(cartPage.getBookNameActualResult(),"Strange Buildings");
    }
}
