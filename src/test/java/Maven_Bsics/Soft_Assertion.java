package Maven_Bsics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Soft_Assertion {
	
	    WebDriver driver;
		
		@BeforeTest
		public void start() {
			driver = new ChromeDriver();
			driver.get("https://artoftesting.com/samplesiteforselenium");
			driver.manage().window().maximize();
		}

// -----------------------Soft Assertion---------------------------		
		
		@Test
		public void test1() {
			
			SoftAssert sa = new SoftAssert();
			
			WebElement radio =driver.findElement(By.xpath("//input[@id='male']//following-sibling::input"));
			radio.click();
			
			boolean selected = driver.findElement(By.xpath("//input[@id='male']//following-sibling::input")).isSelected();
			
			sa.assertFalse(selected, "the value is false"); 
			
//			sa.assertTrue(selected, "the value is false");        
			
			WebElement check = driver.findElement(By.xpath("//input[@class='Automation']")) ;   
			check.click();
			sa.assertAll();    // assertAll() method used in softAssertion
			
	
		}
			
		
		@Test
		public void test2() {
			       
			WebElement check2 =driver.findElement(By.xpath("//input[@class='Performance']"));
			check2.click();

		}

}

