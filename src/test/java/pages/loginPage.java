package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class loginPage extends BasePage{
	public loginPage(WebDriver driver) {
		super(driver);
		
	}


	WebDriver driver;
	@FindBy(xpath="//input[@placeholder='Username']")
	WebElement userName;
	
	@FindBy(xpath="//input[@placeholder='Password']")
	WebElement Password;
	
	@FindBy(xpath="//button[normalize-space()='Login']")
	WebElement loginBtn;
	
	@FindBy(xpath="//p[@class='oxd-text oxd-text--p oxd-alert-content-text']")
	WebElement message;
	
	
	public void Login(String username,String password) throws InterruptedException {
		userName.sendKeys(username);
		Password.sendKeys(password);
		loginBtn.click();
		Thread.sleep(2000);
	}
	public String validateMessage() {
		String actual=message.getText();
		return actual;
	}

}
