package runner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions
(
		features = "src/test/resources/features/post.feature", 
		glue = { "stepdefination","utility" },
		plugin = { "pretty", "html:target/cucumber-reports/report.html", "json:target/cucumber.json", })

public class API_Runner {

}
