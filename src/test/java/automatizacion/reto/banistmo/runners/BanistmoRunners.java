package automatizacion.reto.banistmo.runners;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features/banistmo.feature",
        glue = "automatizacion.reto.banistmo.stepdefinitions",
        snippets = CucumberOptions.SnippetType.CAMELCASE,
        tags = "@escenario1"
)

public class BanistmoRunners {
}
