package Periplus;

import com.periplus.pages.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class BaseTest {

    protected WebDriver driver;
    protected BasePage basePage;
    protected SignInPage signInPage;
    protected HomePage homePage;
    protected AccountPage accountPage;

    private String url = "https://www.periplus.com";

    @BeforeClass
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get(url);
        //create instance basePage
        basePage = new BasePage();
        //set driver
        basePage.setDriver(driver);
        //create instance homePage
        homePage = new HomePage();
        signInPage= homePage.navigateToSignInPage();// otomatis create instance signIn krn dh include
        signInPage.setEmailField("samdwiputra@gmail.com"); //find+clear+setKeys
        signInPage.setPasswordField("Test123*");
        accountPage= signInPage.clickLoginButton();
        basePage.waitForLoading( driver);
        accountPage.clickHomeButton();
    }

    @AfterClass
    public void tearDown() {

    }

}
