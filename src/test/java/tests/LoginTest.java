package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTest extends BaseTest {
    LoginPage loginPage;

    @BeforeMethod
    public void init() {
        driver.navigate().to("https://the-internet.herokuapp.com/login");
        loginPage = new LoginPage(driver);
    }

    @Test
    public void validLogin() {
        loginPage.inputCredentials("tomsmith", "SuperSecretPassword!");
        loginPage.loginUser();
        String message = loginPage.getSuccessMessage();

        Assert.assertTrue(message.contains("You logged into a secure area!"), "Login Failed!");

        loginPage.logoutUser();
    }
}
