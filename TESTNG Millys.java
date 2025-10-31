package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.testng.Assert;

public class Millys {

    WebDriver driver;

    @BeforeClass
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    public void loginTest() throws InterruptedException {
        // Navigate to Account Page
        driver.get("https://satya360.space/my-account-2/");

        // Enter username
        driver.findElement(By.xpath("//div[@class='xoo-el-form-container xoo-el-form-inline']//div[@class='xoo-aff-group xoo-aff-cont-text one xoo-aff-cont-required xoo-el-username_cont']//input"))
                .sendKeys("Satyaprasad18");

        // Enter password
        driver.findElement(By.xpath("//div[@class='xoo-el-form-container xoo-el-form-inline']//div[@class='xoo-el-section xoo-el-active']//input[@placeholder='Password']"))
                .sendKeys("Satyaprasad10@");

        // Click Sign in
        driver.findElement(By.xpath("//div[@class='xoo-el-form-container xoo-el-form-inline']//button[@type='submit'][normalize-space()='Sign in']"))
                .click();

        // Wait for login to complete
        Thread.sleep(3000);

        // Verify login by URL or any element
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("my-account-2") || currentUrl.contains("dashboard"), "Login failed!");
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
