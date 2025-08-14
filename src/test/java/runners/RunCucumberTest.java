package runners;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
    features = "src/test/resources/features",  // caminho para suas features
    glue = {"steps"},                          // pacote dos seus step definitions
    plugin = {"pretty", "html:target/cucumber-report.html"},  // relatórios
    monochrome = true
)
public class RunCucumberTest {
}
