package Maven_Bsics;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class First {
	
	WebDriver driver;
	
	@BeforeTest
	public void start() {
		driver = new ChromeDriver();
		driver.get("https://artoftesting.com/samplesiteforselenium");
	}
	
	@Test
	public void test() throws InterruptedException {
		
		driver.findElement(By.xpath("//input[@name='firstName']")).sendKeys("Reshma");
		driver.findElement(By.xpath("//button[text()='Submit']")).click();
		Thread.sleep(2000);
		
		//double Click
		Actions act = new Actions(driver);
		WebElement double_click = driver.findElement(By.xpath("//button[text()='Double-click to generate alert box']"));
		act.doubleClick(double_click);
		act.build().perform();
		Thread.sleep(2000);
		
		//alert message
		Alert popUp = driver.switchTo().alert();
		popUp.accept();
		
		// Radio button
        driver.findElement(By.xpath("//input[@id='male']//following-sibling::input")).click();  
        Thread.sleep(2000);
        
        //Check Box 
		driver.findElement(By.xpath("//input[@class='Automation']")).click();    
		driver.findElement(By.xpath("//input[@class='Performance']")).click();
		Thread.sleep(2000);
		
		//DropDown
		WebElement drop_down = driver.findElement(By.xpath("//select[@id='testingDropdown']"));
		Select optn = new Select(drop_down);
		optn.selectByVisibleText("Database Testing");
		Thread.sleep(2000);
		
		// alert cancel
		WebElement alert = driver.findElement(By.xpath("//button[text()='Generate Confirm Box']"));
		alert.click();
		Thread.sleep(2000);
		driver.switchTo().alert().dismiss();
		
		//DragandDrop
		WebElement drag = driver.findElement(By.xpath("//img[@id='myImage']"));
		WebElement drop = driver.findElement(By.xpath("//div[@id='targetDiv']"));
		
		act.dragAndDrop(drag, drop);
		act.build().perform();
		Thread.sleep(2000);
	
	}
	
    @AfterTest
	public void end() {
    	driver.close();
    }


}
