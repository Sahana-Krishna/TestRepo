package selenium.cucumberProject.Cucumber;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.cucumber.java.en.*;

public class LoginTestCucumber {
	
	WebDriver driver;
	
	@Given("I am on the login page")
	public void i_am_on_the_login_page() {
	    driver = new ChromeDriver();
	    driver.manage().window().maximize();
	    driver.get("https://www.saucedemo.com/");
	}

	@When("I enter my username and password")
	public void i_enter_my_username_and_password() {
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
	}

	@When("I click the login button")
	public void i_click_the_login_button() {
		driver.findElement(By.id("login-button")).click();
	}

	@Then("I should be navigated to the user dashboard")
	public void i_should_be_navigated_to_the_user_dashboard() {
		 String prdName = driver.findElement(By.xpath("//div[.='Sauce Labs Backpack']")).getText();
		 Assert.assertEquals("Sauce Labs Backpack", prdName);
	     driver.quit();  
	}
	
	@When("I enter my invalid username and password")
	public void i_enter_my_invalid_username_and_password() {
		driver.findElement(By.id("user-name")).sendKeys("user");
		driver.findElement(By.id("password")).sendKeys("pass");
	}

	@Then("error message should be displayed")
	public void error_message_should_be_displayed() {
	    String error = driver.findElement(By.xpath("//h3[@data-test='error']")).getText();
	    Assert.assertEquals("Epic sadface: Username and password do not match any user in this service", error);
	    driver.quit();
	}

}
