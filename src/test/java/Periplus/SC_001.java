package Periplus;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class SC_001 {


    PeriplusShoppingCartTest shoppingCart = new PeriplusShoppingCartTest();

    // Runs code before class

    @BeforeClass
            public void setUp()  {
        shoppingCart.setup();
    }

    @AfterClass
            public void tearDown()  {
        shoppingCart.teardown();
    }


    @Test
    public void periplusAddShoppingCartTestFromHomePage() throws InterruptedException {
        shoppingCart.waitForLoading(shoppingCart.driver);
        List<WebElement> products = shoppingCart.driver.findElements(By.cssSelector(".active .product-content h3 a"));
        WebElement product = products.get(0);
        String bookName = product.getText();
        //check current cart total
       var cartCount = shoppingCart.driver.findElement(By.id("cart_total")).getText();
    new Actions(shoppingCart.driver).moveToElement(product).perform();
        shoppingCart.driver.findElement(By.cssSelector(".active .product-action a.addtocart")).click();
        //wait until product is added to cart
        new WebDriverWait(shoppingCart.driver, Duration.ofSeconds(10)).until(
            driver -> !driver.findElement(By.id("cart_total")).getText().equals(cartCount)
        );
        WebElement cartMenu = shoppingCart.driver.findElement(By.id("show-your-cart"));
        cartMenu.click();
        shoppingCart.waitForLoading( shoppingCart.driver);
        //verify
        String bookNameActualResult =  shoppingCart.driver.findElement(By.cssSelector(".row p a")).getText();
        String quantityActualResult = shoppingCart.driver.findElement(By.className("input-number")).getAttribute("value");

        int quantityActual = Integer.parseInt(quantityActualResult);
        int intCardCount = Integer.parseInt(cartCount);

        Assert.assertEquals(bookNameActualResult, bookName);
        Assert.assertEquals(quantityActual, intCardCount + 1);
    }
}
