package Runner;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
    features = "src/test/resources/features/UserLogin.feature",   // Path to your feature file
    glue = {"StepDefinitions"},                                   // Step definition package
    plugin = {
        "pretty",
        "html:target/cucumber-report.html",                       // HTML report
        "json:target/cucumber-report.json",                       // JSON report (optional, useful for CI)
        "junit:target/cucumber-report.xml"                        // JUnit XML report (optional)
    },
    monochrome = true,                                            // Makes console output readable
    tags = "@Smoke or @Regression"                                // Run by tags
)
public class TestRunner {
}
