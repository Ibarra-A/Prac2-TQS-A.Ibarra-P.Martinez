import io.cucumber.testng.AbstractTestNGCucumberTests;

import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features="src/test/java/features/EAFC27.feature", glue="steps")
public class RunEAFC27Test extends AbstractTestNGCucumberTests{

}

