package testCases;

import java.time.Duration;
import java.util.UUID;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import pages.adminPage;
import utilitities.Base;


public class adminTest extends Base {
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
	@Test
	public void createUser() throws InterruptedException {
		
		commonLogin("Admin","admin123");
		adminPage admin=new adminPage(driver);
		boolean actual=admin.clickAdmin();
		
		Assert.assertTrue(actual);
	
}
}
