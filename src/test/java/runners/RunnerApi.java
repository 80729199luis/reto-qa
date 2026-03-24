package runners;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features/api_contacts.feature",
        glue = {"stepdefinitions.apisteps"},
        plugin = {"pretty"}
)
public class RunnerApi {
}