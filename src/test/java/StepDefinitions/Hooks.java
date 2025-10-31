package StepDefinitions;

import Utilities.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {
    @Before
    public void setup() {
        DriverFactory.getDriver().get("http://satya360.space");
    }

    @After
    public void tearDown() {
        DriverFactory.quitDriver();
    }
}
