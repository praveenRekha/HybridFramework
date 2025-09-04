package testCases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import pages.leavePage;
import utilitities.Base;

public class leaveTest extends Base{
public WebDriver driver;
	
	@BeforeMethod
	@Parameters("browser")
	public void intializeBrowser(String browserName) throws InterruptedException {
		driver=browserSetup(browserName);
	}
	@AfterMethod
	public void tearDown() {
		driver.quit();
	}
	@Test(priority=1)
	public void verifyLeave() throws InterruptedException  {
		commonLogin("Admin","admin123");
		leavePage lp=new leavePage(driver);
		boolean actual = lp.clickLeave();
		Assert.assertTrue(actual);
		
	}
	@Test(priority=2)
	public void failedLeave() throws InterruptedException {
		commonLogin("Admin","admin123");
		leavePage lp=new leavePage(driver);
		boolean actual = lp.clickLeave();
		Assert.assertFalse(actual);
	}
	@Test(priority=3,dependsOnMethods ="failedLeave")
	public void skipLeave() throws InterruptedException {
		commonLogin("Admin","admin123");
		leavePage lp=new leavePage(driver);
		boolean actual = lp.clickLeave();
		Assert.assertTrue(actual);
	}

}
