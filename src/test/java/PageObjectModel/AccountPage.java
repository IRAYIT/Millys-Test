package PageObjectModel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AccountPage {

    WebDriver driver;

    // ✅ Constructor
    public AccountPage(WebDriver driver) {
        this.driver = driver;
    }

    // ✅ Locators
    By usernameField = By.xpath("//div[@class='xoo-el-form-container xoo-el-form-inline']//div[@class='xoo-aff-group xoo-aff-cont-text one xoo-aff-cont-required xoo-el-username_cont']//input");
    By passwordField = By.xpath("//div[@class='xoo-el-form-container xoo-el-form-inline']//div[@class='xoo-el-section xoo-el-active']//input[@placeholder='Password']");
    By signInButton = By.xpath("//div[@class='xoo-el-form-container xoo-el-form-inline']//button[@type='submit'][normalize-space()='Sign in']");

    // ✅ Actions (Methods)

    // Enter username
    public void enterUsername(String username) {
        driver.findElement(usernameField).clear();
        driver.findElement(usernameField).sendKeys(username);
    }

    // Enter password
    public void enterPassword(String password) {
        driver.findElement(passwordField).clear();
        driver.findElement(passwordField).sendKeys(password);
    }

    // Click on Sign In button
    public void clickSignIn() {
        driver.findElement(signInButton).click();
    }

    // Optional — Verify login success (if needed)
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}
