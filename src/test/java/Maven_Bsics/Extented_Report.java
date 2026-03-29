package Maven_Bsics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentHtmlReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class Extented_Report {
	
	WebDriver driver;
	
	ExtentHtmlReporter report;
	ExtentTest test;
	ExtentReports extent;
	
	
	@BeforeTest
	
	public void start() {
		
		report = new ExtentHtmlReporter("./REPORT/myreport.html");   //   store repost to a folder in HTML format 
		report.config().setDocumentTitle("Automation Testing");        // title for the report page
		report.config().setReportName("Test Report");               //    Name for the report
		report.config().setTheme(Theme.DARK);                         //  theme for the report
		
		extent = new ExtentReports();
		extent.attachReporter(report);      // attach extent details to the report
		
		extent.setSystemInfo("HostName", "LocalHost");      // setSystemInfo used for add extent details
		extent.setSystemInfo("OS", "Windows");
		extent.setSystemInfo("TesterName", "Reshma");
		extent.setSystemInfo("Browser", "Chrome");
		
		
		driver = new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Register.html");
		driver.manage().window().maximize();
	}
	
	@Test
	public void Test1() {
		
		test = extent.createTest("URL Verification");             // create test as individual (Test1)
		String url = driver.getCurrentUrl();
		Assert.assertEquals(url, "AutomationTesting.com");
	}
	
	@Test
	public void Test2() {
		
		test = extent.createTest("File Upload");                 // create an another test (Test2)
		WebElement file = driver.findElement(By.xpath("//input[@type='file']"));
		file.sendKeys("C:\\Users\\reshma\\OneDrive\\Desktop\\Selenium Questions.pdf");
	}
	
	@AfterMethod
	public void browserclose(ITestResult result)       // ITestResult - (TestNG Listeners) used to determine the
		                                     // result of a test case execution, status(success, failure, skip)           
	{	
		if(result.getStatus()==ITestResult.FAILURE)       // getStatus() - to get Status
		{
			test.log(Status.FAIL, "Test Case Failed " +result.getName());     // getName() - to get test Name (Test1)
			test.log(Status.FAIL, "Test Case Failed " +result.getThrowable());  // getThrowable() - to get reason for fail or Skip    
		}
		
		else if(result.getStatus()==ITestResult.SKIP)
		{
			test.log(Status.SKIP, "Test Case Failed " +result.getName());
			test.log(Status.SKIP, "Test Case Failed " +result.getThrowable());
		}
		
		else if(result.getStatus()==ITestResult.SUCCESS)
		{
			test.log(Status.PASS, "Test Case Failed " +result.getName());
		}
	}
	
	@AfterTest
	public void end() {
		
		extent.flush();         // flush() - write all logged test data from memory to the actual report document    
		driver.quit();
	}
	

}
