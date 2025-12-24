package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {
    WebDriver driver;

    public LoginPage(WebDriver driver){
        this.driver=driver;
    }

    By username = By.id("username");
    By password = By.id("password");
    By login = By.cssSelector("button[type='submit']");
    By message = By.id("flash");
    By logout = By.cssSelector("a[href='/logout']");

    public void inputCredentials(String usernameValue, String passwordValue) {
        driver.findElement(username).sendKeys(usernameValue);
        driver.findElement(password).sendKeys(passwordValue);
    }

    public void loginUser() {
        driver.findElement(login).click();
    }

    public String getSuccessMessage() {
        return new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.visibilityOfElementLocated(message)).getText();
    }

    public void logoutUser() {
        driver.findElement(logout).click();
    }
}
