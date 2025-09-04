package testCases;

import static org.testng.Assert.assertTrue;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import org.testng.annotations.Parameters;

import pages.logOutPage;
import pages.loginPage;
import utilitities.Base;

public class loginTest extends Base {
	public WebDriver driver;
    
	@BeforeMethod
	@Parameters("browser")
	public void initializeBrowser(String browsername) throws InterruptedException {
		driver = browserSetup(browsername);

	}

	@AfterMethod
	public void tearDown() {
		driver.quit();
	}

	@Test(priority = 1)
	public void loginWithValidCredentials() throws InterruptedException {
		loginPage log = new loginPage(driver);
		log.Login("Admin", "admin123");
        logOutPage logout = new logOutPage(driver);
        boolean actual = logout.validateMessage();
        assertTrue(actual);

	}

	@Test(priority = 2, dataProvider = "data")
	public void loginWithInvalidCredentials(String userName, String Password) throws InterruptedException {
		loginPage log = new loginPage(driver);
		log.Login(userName, Password);
		String actual = log.validateMessage();
        Assert.assertEquals(actual, "Invalid credentials");

	}

}
