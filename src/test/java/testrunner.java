
import org.junit.runner.RunWith;

import com.intuit.karate.junit4.Karate;

import io.cucumber.junit.CucumberOptions;

@RunWith(Karate.class)
@CucumberOptions(features="features",glue = {"stepdefinition"})
public class testrunner {

}
