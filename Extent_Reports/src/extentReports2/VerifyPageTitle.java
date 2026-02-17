package extentReports2;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;

import library.Reusability;

public class VerifyPageTitle {
	WebDriver driver;
	ExtentReports report;
	ExtentTest logger;
	
	@Test
	public void VerifyTitle() {
		report = new ExtentReports("D:/ExtentReports/ExtentReport.html");
		logger = report.startTest("Verify Page Title Using Assert");
		driver = new ChromeDriver();
		
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
		logger.log(LogStatus.INFO, "Browser Launches successfully");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		logger.log(LogStatus.INFO, "Enter User in EditBox");
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		logger.log(LogStatus.INFO, "Enter Password in EditBox");
		driver.findElement(By.xpath("//input[@id='login-button']")).click();
		logger.log(LogStatus.INFO, "Click on Sign-in Button");
		Assert.assertTrue(driver.getTitle().contains("Swag Labs"), "User not able to login successfully - Invalid credentials");
		System.out.println("user able to login successfully - valid credentials");
		logger.log(LogStatus.PASS, "User successfully login application");
	}
	@AfterMethod
	public void tearDown(ITestResult result) {
		if(result.getStatus() == ITestResult.FAILURE) {
			String Screenshotpath = Reusability.getCurrentDateTime();
			logger.log(LogStatus.FAIL, Screenshotpath);
		}
		report.endTest(logger);
		report.flush();
		driver.get("D:/ExtentReports/ExtentReport.html");
	}
}
