package Maven_Bsics;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class MiniPro {
	
	WebDriver driver;
	JavascriptExecutor js;
	
	@BeforeTest
	@Parameters("Browsrs")
	
	public void start(String Browsrs) {
		
		if(Browsrs.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		}
		
		else if(Browsrs.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();
		}
		
		driver.manage().window().maximize();
		driver.get("https://hashboosh.com/");
	}
	
	@Test
	public void test1() throws InterruptedException {
		
		driver.findElement(By.xpath("//input[@aria-label='Search']")).click();
		WebElement search = driver.findElement(By.xpath("//input[@type='text']"));
		search.sendKeys("grace");
		Thread.sleep(2000);
		search.submit();
		Thread.sleep(3000);
		
		js = (JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,100)");
		
		driver.findElement(By.xpath("//button[text()='Journal (12)']")).click();
		Thread.sleep(2000);
		
		js.executeScript("window.scrollBy(0,1000)");
		js.executeScript("window.scrollBy(0,500)");
		
		Thread.sleep(2000);
		
	}
	
	@Test
	public void test2() throws InterruptedException {
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.findElement(By.xpath("//a[text()='New Arrivals']")).click();
		
		js = (JavascriptExecutor)driver;	
		js.executeScript("window.scrollBy(0,2000)");
		
		driver.findElement(By.xpath("//img[@alt='Ivory Rose']")).click();
		
		driver.findElement(By.xpath("//h4[@class='size-chart-title']")).click(); 
		Thread.sleep(2000);
		js.executeScript("window.scrollBy(0,500)");
		Thread.sleep(2000);
		js.executeScript("window.scrollBy(0,-1000)");
		
		driver.findElement(By.xpath("//input[@type='radio']//following::label[2]")).click();
		js.executeScript("window.scrollBy(0,200)");
		
		driver.findElement(By.xpath("//button[@id='AddToCart']")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//a[text()='Shrug Dresses ']")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//img[@alt='Linen Daisy Checks']")).click();
		driver.findElement(By.xpath("//button[@id='AddToCart']")).click();
		
	}
	
	@Test
	public void test3() throws InterruptedException {
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.findElement(By.xpath("//a[text()='Pinafore Picks']")).click();
		js.executeScript("window.scrollBy(0,500)");
		
		driver.findElement(By.xpath("//div[@class='popover-container']//child::button[1]")).click();
		driver.findElement(By.xpath("//span[text()='Price, high to low']")).click();
		Thread.sleep(2000);
		
		Actions act = new Actions(driver);
		WebElement dress = driver.findElement(By.xpath("//img[@alt='Nautical Charm']"));
		act.moveToElement(dress);
		act.build().perform();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//*[@id=\"facet-main\"]/product-list/div/product-item[3]/div[1]/div/button[1]/span[1]/span[1]")).click();	
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//div[@class='block-swatch-list']//child::div[3]")).click();
		driver.findElement(By.xpath("//span[text()='Add to cart']")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//*[@id=\"quick-buy-drawer-product-form-quick-buy--8197726470259-template--17927098564723__main\"]/header/button")).click();
		
		
	}
	
	@Test
	public void test4() {
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		driver.findElement(By.xpath("//a[@aria-label='Cart']")).click();
		WebElement s = driver.findElement(By.xpath("//button[@name='checkout']"));
		wait.until(ExpectedConditions.elementToBeClickable(s)); 
		s.click();
		
		driver.findElement(By.id("email")).sendKeys("Reshma@gmail.com");
		
		driver.findElement(By.name("firstName")).sendKeys("Reshma");
		driver.findElement(By.name("lastName")).sendKeys("Roy");
		driver.findElement(By.name("address1")).sendKeys("Kochi");
		driver.findElement(By.name("address2")).sendKeys("Kakkanad");
		driver.findElement(By.name("city")).sendKeys("Ernakulam");
		driver.findElement(By.name("postalCode")).sendKeys("678542");
		driver.findElement(By.name("phone")).sendKeys("9987887672");
		
		driver.findElement(By.xpath("//input[@id='save_shipping_information']")).click();
//		driver.findElement(By.xpath("//input[@aria-label='Cash on Delivery (COD)']")).click();
		
		driver.findElement(By.xpath("//div[@class='_1fragem32 _1fragemsm _16s97g73r']//following::a[1]")).click();
	}
	
	@Test
	public void test5() throws InterruptedException {
		
		driver.findElement(By.xpath("//a[text()='Track Your Order']")).click();
		driver.findElement(By.xpath("//input[@placeholder='Order No.']")).sendKeys("ht361527");
		driver.findElement(By.xpath("//input[@placeholder='Email or Phone number']")).sendKeys("9987887672");
		
		driver.findElement(By.xpath("//button[@id='sp_tracking_order']")).click();
		Thread.sleep(2000);
		
		driver.navigate().back();
		Thread.sleep(2000);
		
//		driver.findElement(By.xpath("//a[@aria-label='Cart']//preceding::a[1]")).click();
//		driver.findElement(By.xpath("//input[@placeholder='Email']")).sendKeys("rshma@gmail.com");
		
		driver.findElement(By.xpath("//*[@id=\"shopify-section-template--17927097909363__main\"]/section/div/div[2]/div/div[2]/safe-sticky/form/button")).click();
		driver.findElement(By.xpath("//p[text()='Cash on Delivery']")).click();
		
		driver.findElement(By.xpath("//span[text()='Hashboosh']")).click();
		
	}
	
	@AfterTest
	public void end() {
		driver.quit();
	}
	

}
