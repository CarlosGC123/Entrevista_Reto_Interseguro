package runner;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.junit.runners.SerenityRunner;
import org.junit.runner.RunWith;

@RunWith(SerenityRunner.class)

@CucumberOptions(
        features = "src/test/features",
        glue = "stepdefinition",
        plugin = {"pretty"},
        tags="@ESC01_CP02",
        snippets = CucumberOptions.SnippetType.CAMELCASE
)
public class Runner {



}