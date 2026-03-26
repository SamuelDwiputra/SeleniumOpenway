package Periplus;

import com.periplus.pages.CartPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SC_001 extends BaseTest {

    protected CartPage cartPage;
//    @Test
//    public void periplusAddShoppingCartTestFromHomePage() throws InterruptedException {
//        shoppingCart.waitForLoading(shoppingCart.driver);
//        List<WebElement> products = shoppingCart.driver.findElements(By.cssSelector(".active .product-content h3 a"));
//        WebElement product = products.get(0);
//        String bookName = product.getText();
//        //check current cart total
//       var cartCount = shoppingCart.driver.findElement(By.id("cart_total")).getText();
//    new Actions(shoppingCart.driver).moveToElement(product).perform();
//        shoppingCart.driver.findElement(By.cssSelector(".active .product-action a.addtocart")).click();
//        //wait until product is added to cart
//        new WebDriverWait(shoppingCart.driver, Duration.ofSeconds(10)).until(
//            driver -> !driver.findElement(By.id("cart_total")).getText().equals(cartCount)
//        );
//        WebElement cartMenu = shoppingCart.driver.findElement(By.id("show-your-cart"));
//        cartMenu.click();
//        shoppingCart.waitForLoading( shoppingCart.driver);
//        //verify
//        String bookNameActualResult =  shoppingCart.driver.findElement(By.cssSelector(".row p a")).getText();
//        String quantityActualResult = shoppingCart.driver.findElement(By.className("input-number")).getAttribute("value");
//
//        int quantityActual = Integer.parseInt(quantityActualResult);
//        int intCardCount = Integer.parseInt(cartCount);
//
//        Assert.assertEquals(bookNameActualResult, bookName);
//        Assert.assertEquals(quantityActual, intCardCount + 1);
//    }
    @Test
    public void addNewItemToCartFromItemPage() {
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
