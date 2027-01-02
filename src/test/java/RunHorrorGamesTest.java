import io.cucumber.testng.AbstractTestNGCucumberTests;

import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features="src/test/java/features/HorrorGames.feature", glue="steps")
public class RunHorrorGamesTest extends AbstractTestNGCucumberTests{

}
