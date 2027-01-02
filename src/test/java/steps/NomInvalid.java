package steps;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class NomInvalid {

    WebDriver driver;

    @Given("the user is in the Steam store for negative search")
    public void theUserIsInTheSteamStoreForNegativeSearch() 
    {
        System.setProperty("webdriver.gecko.driver", "drivers/geckodriver.exe");
        this.driver = new FirefoxDriver();
        driver.navigate().to("https://store.steampowered.com/?l=spanish");
    }

    @When("the user enters \"asdfghjkl123456\" in the search bar")
    public void theUserEntersInTheSearchBar() {
    	driver.findElement(By.className("rFKwchjD-WU-")).sendKeys("asdfghjkl123456");
    }

    @When("the user submits the search")
    public void theUserSubmitsTheSearch() {
    	driver.findElement(By.className("A42lZ-U1dhI-")).click();
    }

    @Then("a message indicating no results were found should be displayed")
    public void aMessageIndicatingNoResultsWereFoundShouldBeDisplayed() {
        String text = driver.findElement(By.className("search_results_count")).getText();
        Assert.assertEquals(text, "0 resultados coinciden con la búsqueda.");

        driver.quit();
    }
}