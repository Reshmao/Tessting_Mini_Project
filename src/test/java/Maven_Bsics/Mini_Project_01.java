package Maven_Bsics;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Mini_Project_01 {
	
	WebDriver driver;
	JavascriptExecutor js;
	
	@BeforeTest
	
	@Parameters("Browserss")
	
	public void start(String Browserss) {     		
		
		if (Browserss.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();	
		}
		
		else if (Browserss.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();	
		}
		driver.manage().window().maximize();
		
		driver.get("https://hashboosh.com/");
		
	}
	
	@Test
	public void test1() throws InterruptedException {
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		js = (JavascriptExecutor)driver;	
		js.executeScript("window.scrollBy(0,2000)");
		
		driver.findElement(By.xpath("//a[text()='Buy now']")).click();
		js.executeScript("window.scrollBy(0,500)");
		
		driver.findElement(By.xpath("//h4[@class='size-chart-title']")).click(); 
		Thread.sleep(2000);
		js.executeScript("window.scrollBy(0,500)");
		Thread.sleep(2000);
		js.executeScript("window.scrollBy(0,-1000)");
		
		
		driver.findElement(By.xpath("//input[@type='radio']//following::label[2]")).click();
		js.executeScript("window.scrollBy(0,200)");
		
		driver.findElement(By.xpath("//button[@id='AddToCart']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[text()='New Arrivals']")).click();
		
		driver.findElement(By.xpath("//img[@alt='Linen Daisy Checks']")).click();
		driver.findElement(By.xpath("//button[@id='AddToCart']")).click();
		
	}
	
	@Test
	public void test2() throws InterruptedException {
		
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.findElement(By.xpath("//a[@aria-label='Cart']")).click();
		driver.findElement(By.xpath("//button[@title='Close']")).click();
		
		driver.findElement(By.xpath("//a[text()='Pinafore Picks']")).click();
		Thread.sleep(2000);
		js.executeScript("window.scrollBy(0,500)");
		
		driver.findElement(By.xpath("//div[@class='popover-container']//child::button[1]")).click();
		driver.findElement(By.xpath("//span[text()='Price, high to low']")).click();
		
		Actions act = new Actions(driver);
		WebElement dress = driver.findElement(By.xpath("//img[@alt='Cloudscape Chic']"));
		act.moveToElement(dress);
		driver.findElement(By.xpath("//span[text()='Quick view']")).click();	
				
	}
	
	@Test
	public void test3() throws InterruptedException {
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.findElement(By.xpath("//a[@aria-label='Cart']")).click();
		driver.findElement(By.xpath("//button[@form='mini-cart-form']")).click();
		
		driver.findElement(By.id("email")).sendKeys("Reshma@gmail.com");
		
		driver.findElement(By.name("firstName")).sendKeys("Reshma");
		driver.findElement(By.name("lastName")).sendKeys("Roy");
		driver.findElement(By.name("address1")).sendKeys("Kochi");
		driver.findElement(By.name("address2")).sendKeys("Kakkanad");
		driver.findElement(By.name("city")).sendKeys("Ernakulam");
		driver.findElement(By.name("postalCode")).sendKeys("678542");
		driver.findElement(By.name("phone")).sendKeys("9987887672");
		
		driver.findElement(By.xpath("//input[@id='save_shipping_information']")).click();
		driver.findElement(By.xpath("//input[@aria-label='Cash on Delivery (COD)']")).click();
		
		
	}


}
