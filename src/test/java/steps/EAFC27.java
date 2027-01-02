package steps;

import org.openqa.selenium.*;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;


//timers
import java.time.Duration;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class EAFC27 {
	WebDriver driver;
	
	@Given("the user is in the EA FC index page")
	public void theUserIsTheEAFCInIndexPage()
	{
		System.setProperty("webdriver.gecko.driver","drivers/geckodriver.exe");
		this.driver = new FirefoxDriver();
		driver.navigate().to("https://store.steampowered.com/?l=spanish");
	}
	
	@When("the user clicks the search bar")
	public void theUserClicksTheSearchBar()
	{
		driver.findElement(By.className("Tx-rbJxeMFs-")).click();
	}
	
	@When("the user enters EA FC in the search bar")
	public void theUserEntersEAFCInTheSearchBar()
	{
		driver.findElement(By.className("rFKwchjD-WU-")).sendKeys("EA FC 27");
	}
	
	@When("the user clicks the search button")
	public void theUserClicksTheSearchButton()
	{
		driver.findElement(By.className("A42lZ-U1dhI-")).click();
	}
	
	@Then("the first game that appears is EA FC")
	public void theFirstGameThatAppearsIsEAFC()
	{
		String title = driver.findElement(By.cssSelector(".search_name.ellipsis")).getText();

		Assert.assertEquals(title,"EA SPORTS FC™ 27");
		
		driver.quit();
	
	}

}

