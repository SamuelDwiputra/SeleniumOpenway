//package Periplus;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.Wait;
//import org.openqa.selenium.support.ui.WebDriverWait;
//import org.testng.Assert;
//import org.testng.annotations.AfterClass;
//import org.testng.annotations.BeforeClass;
//import org.testng.annotations.Test;
//
//import java.time.Duration;
//import java.util.List;
//
//
//public class PeriplusShoppingCartTest {
//
//    WebDriver driver;
//
//    public void waitForLoading(WebDriver driver){
//    new WebDriverWait(driver, Duration.ofSeconds(10)).until(
//            ExpectedConditions.visibilityOfElementLocated(By.className("preloader"))
//    );
//    new WebDriverWait(driver, Duration.ofSeconds(10)).until(
//            ExpectedConditions.invisibilityOfElementLocated(By.className("preloader"))
//    );
//
//    }
//
//    public void waitForModal(WebDriver driver){
//        new WebDriverWait(driver, Duration.ofSeconds(10)).until(
//                ExpectedConditions.visibilityOfElementLocated(By.className("modal-body"))
//        );
//        new WebDriverWait(driver, Duration.ofSeconds(10)).until(
//                ExpectedConditions.invisibilityOfElementLocated(By.className("modal-body"))
//        );
//
//    }
//    // Runs code before class
//    @BeforeClass
//    public void setup()  {
//        driver = new ChromeDriver();
//        driver.manage().window().maximize();
//        driver.get("https://www.periplus.com");
//        //steps : 1. find element
//
//        //by.byclassname != by.classname, so with cssSelector,id,linkText,name,partialLinkText,tagname,xpath)
//        //inspect and find classname - > unique attribute (id attribute / name attribute)
//
//        //1. WebElement = interface that represents the HTML element
//        WebElement signIn = driver.findElement(By.id("nav-signin-text"));
//        signIn.click();
//        WebElement email = driver.findElement(By.name("email"));
//        email.sendKeys("samdwiputra@gmail.com");
//
//        //2. var automatically6 infers datatype to driver.findElement
//        var password = driver.findElement(By.name("password"));
//        password.sendKeys("Test123*");
//
//        //3. find element by tagname i.e. <button> -> By.tagName("button") cmn kalo ada 1 tagname itu, krn disini banyak button, jadi ga
//        driver.findElement(By.id("button-login")).click();
//
//        //now in Account Details go to home page, use css selector classname then a inside
//        //driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
//        //Thread.sleep(5000);
//        waitForLoading( driver);
//        var homePage = driver.findElement(By.cssSelector(".logo a"));
//        homePage.click();
//
//
//
//    }
//
//    // cleans up test -> post condition
//    @AfterClass
//    public void teardown() {
//        // quit every windows and quits driver, if close only closes window
//      //  driver.quit();
//
//    }
//
//    @Test
//    public void periplusShoppingCartTest() {
//        //Now, we're in home page
//        waitForLoading( driver);
//        //get a list of products and get the first active one / get the first product
//        WebElement product = driver.findElements(By.cssSelector(".active .product-content h3 a")).get( 0 );
//        product.click();
//
//        waitForLoading( driver);
//        //in productPage search for bookname
//        WebElement bookNameElement = driver.findElement(By.tagName("h2"));
//        String bookName = bookNameElement.getText();
//        //also it's quantity
//        WebElement quantityElement = driver.findElement(By.className("input-number"));
//        String quantity = quantityElement.getAttribute("value");
//
//        //add to cart
//        WebElement addToCartButton = driver.findElement(By.className("btn-add-to-cart"));
//        addToCartButton.click();
//
//        waitForModal( driver);
//
//        // go to cart menu
//        WebElement cartMenu = driver.findElement(By.id("show-your-cart"));
//        cartMenu.click();
//
//        waitForLoading(driver);
//        //verify
//        String bookNameActualResult =  driver.findElement(By.cssSelector(".row p a")).getText();
//        String quantityActualResult = driver.findElement(By.className("input-number")).getAttribute("value");
//
//        Assert.assertEquals(bookNameActualResult, bookName);
//        Assert.assertEquals(quantityActualResult, quantity);
//
//    }
//}
