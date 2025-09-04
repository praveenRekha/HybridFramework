package testCases;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;



import pages.pimPage;
import utilitities.Base;

public class pimTest extends Base {
	public WebDriver driver;
	@BeforeTest
	@Parameters("browser")
	public void intializeBrowser(String browserName) throws InterruptedException {
		driver=browserSetup("chrome");
		
	}
	@AfterTest
	public void tearDown() {
		driver.quit();
	}
	@Test
	public void addEmployee() throws InterruptedException {
		
		commonLogin("Admin","admin123");
		pimPage pm=new pimPage(driver);
		boolean actual = pm.clickPim();
		
		Assert.assertTrue(actual);
		
		
	}
	

}
