package BDD;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class SauceDemo_StepDef {
	
	WebDriver driver;

	
	@Given("user on Login Page")
	public void user_on_login_page() {
		driver=new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
	}

	@When("user Username")
	public void user_username() {
		driver.findElement(By.xpath("//input[@id='user-name']")).sendKeys("standard_user");

	}

	@When("user Enter Password")
	public void user_enter_password() {
		driver.findElement(By.id("password")).sendKeys("secret_sauce");

	}

	@When("user Click on Login Button")
	public void user_click_on_login_button() {
		driver.findElement(By.name("login-button")).click();

	}

	@When("user click on product image")
	public void user_click_on_product_image() throws InterruptedException {
	   driver.findElement(By.className("inventory_item_img")).click();
	   Thread.sleep(3000);
	}

	@When("user click on add to card button")
	public void user_click_on_add_to_card_button() throws InterruptedException {
	    driver.findElement(By.id("add-to-cart")).click();
	    Thread.sleep(3000);
	}

	@When("user click on back to product")
	public void user_click_on_back_to_product() {
	    driver.findElement(By.xpath("//button[text()='Back to products']")).click();

	}

	@When("user click on checkbox")
	public void user_click_on_checkbox() {
	   driver.findElement(By.xpath("//a[@class='shopping_cart_link']")).click();
	}

	@When("user click on checkout button")
	public void user_click_on_checkout_button() {
	    driver.findElement(By.id("checkout")).click();

	}

	@When("user enter first name")
	public void user_enter_first_name() {
        driver.findElement(By.xpath("//input[@id='first-name']")).sendKeys("Bunty");

	}

	@When("user enter last namwe")
	public void user_enter_last_namwe() {
        driver.findElement(By.xpath("//input[@id='last-name']")).sendKeys("Sabat");

	}

	@When("user enter postal code")
	public void user_enter_postal_code() {
        driver.findElement(By.xpath("//input[@id='postal-code']")).sendKeys("12345");

	}

	@When("user click on continue button")
	public void user_click_on_continue_button() {
        driver.findElement(By.xpath("//input[@id='continue']")).click();

	}

	@When("user click on finish button")
	public void user_click_on_finish_button() {
        driver.findElement(By.xpath("//button[@id='finish']")).click();

	}

	@When("user click on menu button")
	public void user_click_on_menu_button() {
        driver.findElement(By.xpath("//button[@type='button']")).click();

	}

	@When("user click on logout button")
	public void user_click_on_logout_button() throws InterruptedException {
	    Thread.sleep(3000);
//	    driver.findElement(By.xpath("//button[text()='Back Home']")).click();
//	    Thread.sleep(3000);
        driver.findElement(By.xpath("//a[@id='logout_sidebar_link']")).click();


	}

	@Then("user should logout successfully completed")
	public void user_should_logout_successfully_completed() {
		String exp="Swag Labs";
		String act= driver.findElement(By.xpath("//div[@class='login_logo']")).getText();
		Assert.assertEquals(act, exp);
		System.out.println("Navigatio to the Home Page Successfully ");
		   driver.close();
		
		
			}
	
}