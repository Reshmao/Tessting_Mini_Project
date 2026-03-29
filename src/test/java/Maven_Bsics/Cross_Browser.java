package Maven_Bsics;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Cross_Browser {
	
	WebDriver driver;
	
	@BeforeTest
	
	@Parameters("browser")    // to pass name of the parameter to test method
	
	public void setup(String browser) {     //(String browser) passed parameters 
		
		
		if (browser.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
			
		}
		
		else if (browser.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();
			
		}
		
//		else {
//			driver = new FirefoxDriver();
//			
//		}
		driver.manage().window().maximize();
		
		driver.get("https://artoftesting.com/samplesiteforselenium");
	}
	
	@Test
	public void test() throws InterruptedException {
		
		
		driver.findElement(By.xpath("//input[@id='fname']")).sendKeys("Reshmaaa");
		driver.findElement(By.xpath("//button[@id='idOfButton']")).click();
		
		Actions act = new Actions(driver);
		
		WebElement doubletap = driver.findElement(By.xpath("//button[text()='Double-click to generate alert box']"));
		act.doubleClick(doubletap);
		act.build().perform();
		Thread.sleep(2000);
		
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.alertIsPresent());
		Alert popup = driver.switchTo().alert();
		popup.accept();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//input[@id='female']")).click();
		driver.findElement(By.xpath("//input[@class='Automation']")).click();
		
		
		WebElement drag = driver.findElement(By.xpath("//img[@alt='art of testing']"));
		WebElement drop = driver.findElement(By.xpath("//div[@ondrop='drop(event)']"));
		act.dragAndDrop(drag, drop);
		act.build().perform();
		

	}

}
