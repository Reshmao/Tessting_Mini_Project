package Maven_Bsics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Hard_assertion {
	
    WebDriver driver;
	
	@BeforeTest
	public void start() {
		driver = new ChromeDriver();
		driver.get("https://artoftesting.com/samplesiteforselenium");
		driver.manage().window().maximize();
	}

	//-----------------------Hard Assertion---------------------------		
// hard assertion used for comparing actual result and expected result by using assertion
	
	@Test
	public void test1() {
		WebElement radio =driver.findElement(By.xpath("//input[@id='male']//following-sibling::input"));
		radio.click();
		
		boolean selected = driver.findElement(By.xpath("//input[@id='male']//following-sibling::input")).isSelected();
		
		Assert.assertFalse(selected, "the value is false");  // 'assertFalse' here forms HardAssertion
		
//		Assert.assertTrue(selected, "the value is false");   // 'assertTrue'
		
		WebElement check = driver.findElement(By.xpath("//input[@class='Automation']")) ;   
		check.click();          // code didn't generate when the assertion become False
	                                      // but the balance test2() will generate.
	}
	
	@Test
	public void test2() {
		
		WebElement check2 =driver.findElement(By.xpath("//input[@class='Performance']"));
		check2.click();

	}

}
