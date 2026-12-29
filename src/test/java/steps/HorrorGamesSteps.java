package steps;

import org.openqa.selenium.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;


//timers
import java.time.Duration;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HorrorGamesSteps {
	WebDriver driver;
	
	@Given("the user is in index page")
	public void theUserIsInIndexPage()
	{
		System.setProperty("webdriver.gecko.driver","drivers/geckodriver.exe");
		driver = new FirefoxDriver();
		driver.navigate().to("https://store.steampowered.com/?l=spanish");
	}
	/*
	@When("the user clicks the consent button")
	public void userClicksConsent()
	{
		driver.findElement(By.id("acceptAllButton")).click();
	}
	*/
	@When("the user clicks the categories button")
	public void userClicksProductOption()
	{
		driver.findElement(By.xpath("//button[contains(., 'Categorías')]")).click();
	}
	
	@When("the user clicks the see all button")
	public void userEntersDressInSearchBar()
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		wait.until(ExpectedConditions.elementToBeClickable(
		    By.xpath("//a[contains(@href,'/tag/browse')]")
		)).click();
	}
	
	@When("the user clicks the horror category")
	public void userClicksSearchButton()
	{
		driver.findElement(By.xpath("//div[contains(@data-tagid,1667)]")).click();
	}
	
	@Then("the list appears")
	public void theListAppears()
	{
		//referencia para luego
		//String title = driver.findElement(By.className("features_items")).getText();
		
		String url = driver.getCurrentUrl();
		Assert.assertEquals(url,"https://store.steampowered.com/tag/browse/#global_1667");
	
	}

}
