package Maven_Bsics;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Task_01 {
	
	WebDriver driver;

//Launch the browser.	
	@BeforeTest
	public void start() {
		driver = new ChromeDriver();
		driver.get("https://practice.expandtesting.com/login");
		driver.manage().window().maximize();
	}

	@Test
	public void test() {
		
//Verify that the login page is displayed successfully. 
		
	  String actualTitle = driver.getTitle();
	  System.out.println("Title: " +actualTitle);
	  String ExpectedTitle = "Test Login Page for Automation Testing Practice";
	  Assert.assertEquals(actualTitle, ExpectedTitle);
		
// Navigate to the login page URL.	
	  
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys("practice");
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys("SuperSecretPassword!");
		
		driver.findElement(By.xpath("//button[@type='submit']")).click();

// Verify that the user is redirected to the /secure page.
		
		String crrntURL = driver.getCurrentUrl();
		System.out.println("URL: "+crrntURL);
		Assert.assertTrue(crrntURL.contains("/secure"));
		
//Confirm the success message "You logged into a secure area!" is visible.	
		
		 String actualMessage = driver.findElement(By.xpath("//div[@id='flash']")).getText();
		 System.out.println("Actual Message: "+actualMessage);
	     String expectedMessage = "You logged into a secure area!";
	     Assert.assertEquals(actualMessage, expectedMessage);
	    
//Verify that a Logout button is displayed.
	     JavascriptExecutor js = (JavascriptExecutor)driver;
	     
	     WebElement logout = driver.findElement(By.xpath("//i[text()=' Logout']"));
	     js.executeScript("arguments[0].scrollIntoView();",logout); 

	     boolean displayed = driver.findElement(By.xpath("//i[text()=' Logout']")).isDisplayed();
	     Assert.assertTrue(displayed);
	     logout.click();
	     
	     
	     
		
	}


}
