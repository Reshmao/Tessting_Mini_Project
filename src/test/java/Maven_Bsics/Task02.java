package Maven_Bsics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Task02 {
	
WebDriver driver;
	
	@BeforeTest
	public void start() {
		driver = new EdgeDriver();
			
	}
	
	@Test
	public void test1() throws InterruptedException {
		
		driver.get("https://practice.expandtesting.com/register");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Renita");
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys("SuperSecretPassword!");
		driver.findElement(By.xpath("//input[@name='confirmPassword']")).sendKeys("SuperSecretPassword!");
		driver.findElement(By.xpath("//button[text()='Register']")).click();
		Thread.sleep(2000);

//Verify that the user is redirected to the Login page (/login).
		
		String crrntURL = driver.getCurrentUrl();
		Assert.assertTrue(crrntURL.contains("/login"));
		
// Confirm that the success message "Successfully registered, you can log in now." is displayed.
		
		String sucessMsg = driver.getPageSource();
		Assert.assertTrue(sucessMsg.contains("Successfully registered, you can log in now"));
		
	}
	
	@Test
	public void test2() throws InterruptedException {
		
		driver.get("https://practice.expandtesting.com/register");
		
// Leave the Username field blank.
		
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys("SuperSecretPassword!");
		driver.findElement(By.xpath("//input[@name='confirmPassword']")).sendKeys("SuperSecretPassword!");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[text()='Register']")).click();
		Thread.sleep(2000);
		
// Verify that an error message "All fields are required." is displayed.
		
		String msg = driver.getPageSource();
		Assert.assertTrue(msg.contains("All fields are required."));
		

	}
	
	@AfterTest
	public void end() {
		driver.quit();
	}

}
