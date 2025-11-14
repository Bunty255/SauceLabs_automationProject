package BDD;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
		features="src\\test\\resources\\featurefiles\\suace.feature",
		glue= {"BDD"}
		)

public class SauceDemoRunner {

}
