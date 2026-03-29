package Maven_Bsics;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class saucedemo {
	
	WebDriver driver;
	
	@BeforeTest
	
	@Parameters("browsers")  
	
	public void setup(String browsers) 
	{   
		if (browsers.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();	
		}
		
		else if (browsers.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();	
		}
		
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void test1() throws InterruptedException {
		
		driver.findElement(By.xpath("//input[@id='user-name']")).sendKeys("standard_user");
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("secret_sauce");
//		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//input[@id='login-button']")).click();
			
	}
	
	@Test
	public void test2() throws InterruptedException {
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		WebElement sortPrdct = driver.findElement(By.xpath("//select[@class='product_sort_container']"));
		Select optn = new Select(sortPrdct);
		optn.selectByVisibleText("Price (low to high)");
//		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//button[text()='Add to cart']//following::button[5]")).click();
//		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[@class='shopping_cart_link']")).click();
//		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[text()='Checkout']")).click();
		
		driver.findElement(By.xpath("//input[@name='firstName']")).sendKeys("Reshma");
		driver.findElement(By.xpath("//input[@name='lastName']")).sendKeys("Roy");
		driver.findElement(By.xpath("//input[@name='postalCode']")).sendKeys("667733");
//		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//input[@name='continue']")).click();
		
		driver.findElement(By.xpath("//button[@name='finish']")).click();
		
		
		String message = driver.getPageSource();
		Assert.assertTrue(message.contains("Thank you for your order!"));
		
		SoftAssert sa = new SoftAssert();
		
		 String actualtext = driver.findElement(By.xpath("//button[text()='Back Home']")).getText();
	     String expectedtext = "Back Home";
		sa.assertEquals(actualtext, expectedtext);
		
		driver.findElement(By.xpath("//button[text()='Back Home']")).click();
//		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//button[text()='Open Menu']")).click();
//		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//a[text()='Logout']")).click();
	
	}
	
	@AfterTest
	public void end() {
		
		driver.quit();
	}

}
