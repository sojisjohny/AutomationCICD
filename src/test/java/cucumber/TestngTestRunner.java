package cucumber;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features ="src/test/java/cucumber",glue ="rahulshettyacademy1.StepDefinition1", tags="@Regression",monochrome=true,plugin ={"html:target/cucumber.html"})
public class TestngTestRunner extends AbstractTestNGCucumberTests{

}
