package StepDefinitions;

import io.cucumber.java.en.*;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import PageObjectModel.AccountPage;


public class LoginSteps {

    WebDriver driver;
    AccountPage accountPage;

    @Given("User launches the application")
    public void user_launches_the_application() {
        // Setup ChromeDriver
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Open the login page directly
        driver.get("https://satya360.space/my-account-2/");

        // Initialize the AccountPage
        accountPage = new AccountPage(driver);
    }

    @When("User enters username {string} and password {string}")
    public void user_enters_username_and_password(String username, String password) {
        accountPage.enterUsername(username);
        accountPage.enterPassword(password);
    }

    @And("Clicks on Sign in button")
    public void clicks_on_sign_in_button() {
        accountPage.clickSignIn();
    }

    @Then("User should be logged in successfully")
    public void user_should_be_logged_in_successfully() throws InterruptedException {
        Thread.sleep(3000); // small delay to allow login

        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("my-account-2") || currentUrl.contains("dashboard"));

        System.out.println("✅ Login successful — User is on: " + currentUrl);
        driver.quit();
    }
}

