package runner;

import io.cucumber.testng.CucumberOptions;
import io.cucumber.testng.AbstractTestNGCucumberTests;

@CucumberOptions(features = "src/test/resources/features",
					glue = {"stepdefinitions", "hooks"},
					plugin = {"pretty","html:target/report.html"})

public class TestRunner extends AbstractTestNGCucumberTests {
	
	

}
