import io.cucumber.testng.AbstractTestNGCucumberTests;

import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features="src/test/java/features/NomInvalid.feature", glue="steps")
public class RunNomInvalid extends AbstractTestNGCucumberTests{

}

