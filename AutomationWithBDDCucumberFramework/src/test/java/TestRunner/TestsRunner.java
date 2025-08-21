package TestRunner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@SuppressWarnings("deprecation")
@RunWith(Cucumber.class)

@CucumberOptions(
features = {"datadriventesting.feature"},
glue = {"datadriventesting.java"},
dryRun = false,
monochrome = true
)
public class TestsRunner {
	

}
