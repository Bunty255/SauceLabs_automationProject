package automationProject;

import java.awt.Desktop.Action;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SuaceDemo {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver","Drivers/chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.saucedemo.com");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@id='user-name']")).sendKeys("standard_user");
		Thread.sleep(3000);
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		Thread.sleep(3000);
		driver.findElement(By.name("login-button")).click();
		Thread.sleep(3000);
//		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
//		wait.until(ExpectedConditions.alertIsPresent());
//        driver.switchTo().alert().accept();
		driver.findElement(By.xpath("//div[@class='right_component']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//option[@value='za']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//img[@alt='Test.allTheThings() T-Shirt (Red)']")).click();
		Thread.sleep(3000);
	    driver.findElement(By.xpath("//button[@name='add-to-cart']")).click();
	    Thread.sleep(3000);
	    driver.findElement(By.xpath("//button[text()='Remove']")).click();
	    Thread.sleep(3000);
	    driver.findElement(By.xpath("//button[@id='back-to-products']")).click();
	    Thread.sleep(3000);
		driver.findElement(By.xpath("//option[@value='lohi']")).click();
	    Thread.sleep(3000);
	    driver.findElement(By.xpath("//img[@alt='Sauce Labs Onesie']")).click();
        Thread.sleep(3000);
        driver.findElement(By.xpath("//button[@id='add-to-cart']")).click();
        Thread.sleep(3000);
        driver.findElement(By.xpath("//img[@alt='Go back']")).click();
        Thread.sleep(3000);
		driver.findElement(By.xpath("//option[@value='hilo']")).click();
        Thread.sleep(3000);
		driver.findElement(By.xpath("//img[@alt='Sauce Labs Fleece Jacket']")).click();
        Thread.sleep(3000);
        driver.findElement(By.id("add-to-cart")).click();
        Thread.sleep(3000);
        driver.findElement(By.xpath("//img[@alt='Go back']")).click();
        Thread.sleep(3000);
        driver.findElement(By.xpath("//a[@class='shopping_cart_link']")).click();
        Thread.sleep(3000);
        driver.findElement(By.xpath("//button[@id='continue-shopping']")).click();
        Thread.sleep(3000);
        driver.findElement(By.xpath("//img[@alt='Sauce Labs Backpack']")).click();
        Thread.sleep(3000);
        driver.findElement(By.xpath("//button[@id='add-to-cart']")).click();
        Thread.sleep(3000);
        driver.findElement(By.xpath("//a[@data-test='shopping-cart-link']")).click();
        Thread.sleep(3000);
        driver.findElement(By.xpath("//button[@id='remove-sauce-labs-onesie']")).click();
        Thread.sleep(3000);
        driver.findElement(By.xpath("//button[@id='checkout']")).click();
        Thread.sleep(3000);
        driver.findElement(By.xpath("//input[@id='first-name']")).sendKeys("Bunty");
        Thread.sleep(3000);
        driver.findElement(By.xpath("//input[@id='last-name']")).sendKeys("Sabat");
        Thread.sleep(3000);
        driver.findElement(By.xpath("//input[@id='postal-code']")).sendKeys("12345");
        Thread.sleep(3000);
        driver.findElement(By.xpath("//input[@id='continue']")).click();
        Thread.sleep(3000);
        driver.findElement(By.xpath("//button[@id='finish']")).click();
        Thread.sleep(3000);
        driver.findElement(By.xpath("//button[@type='button']")).click();
        Thread.sleep(3000);
        driver.findElement(By.xpath("//a[@id='logout_sidebar_link']")).click();
        Thread.sleep(3000);
        driver.close();

      
	
	}

}