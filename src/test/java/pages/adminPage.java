package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class adminPage extends BasePage {
	public adminPage(WebDriver driver) {
		super(driver);
		
	}


	WebDriver driver;
	@FindBy(xpath="//li[1]//a[1]//span[1]")
	WebElement admin;
	
	@FindBy(xpath="//h5[normalize-space()='System Users']")
	WebElement message;
	
	public boolean clickAdmin() throws InterruptedException {
		admin.click();
		Thread.sleep(1000);
		boolean actual = message.isDisplayed();
		return actual;
	}

}
