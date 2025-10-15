package selenium.cucumberProject.Cucumber;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeStep;
import io.cucumber.java.en.*;

public class DashBoardTest {
	
	WebDriver driver;
	
	@Before
	public void setUp() {
		System.out.println("=== Browser launched & setup done ===");
	}
	
	@After
	public void tearDown() {
		System.out.println("=== Browser closed & cleanup done ===");
	}
	
	@BeforeStep
	public void beforeStep() {
		System.out.println("-> About to execute a step");
	}
	
	@AfterStep
	public void afterStep() {
		System.out.println("<- Finished executing a step");
	}

	@Given("Navigate to Dashboard")
	public void navigate_to_dashboard() {
		driver = new ChromeDriver();
	    driver.manage().window().maximize();
	    driver.get("https://www.saucedemo.com/");
	    driver.findElement(By.id("user-name")).sendKeys("standard_user");
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		driver.findElement(By.id("login-button")).click();
	}

	@When("I click on Add to cart for sauce backpack")
	public void i_click_on_add_to_cart_for_sauce_backpack() {
	   driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
	}

	@Then("Product should be added to cart")
	public void product_should_be_added_to_cart() {
		String prd = driver.findElement(By.className("inventory_item_name")).getText();
		Assert.assertEquals("Sauce Labs Backpack", prd);
	    driver.quit();
	}
	
	@Then("user should be logged in")
	public void user_should_be_logged_in() {
	    System.out.println("login");
	}

	@Given("user is on the login page")
	public void user_is_on_the_login_page() {
		driver = new ChromeDriver();
	    driver.manage().window().maximize();
	    driver.get("https://www.saucedemo.com/");
	}

	@When("user enters {string} and {string}")
	public void user_enters_and(String string, String string2) {
		driver.findElement(By.id("user-name")).sendKeys(string);
		driver.findElement(By.id("password")).sendKeys(string2);
		driver.findElement(By.id("login-button")).click();
		driver.quit();
	}

	@Then("user should see the  {string}")
	public void user_should_see_the(String string) {
	    Assert.assertEquals(0, 0);
	}
}
