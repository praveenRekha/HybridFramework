package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import utilitities.Base;

public class pimPage extends BasePage {
	public pimPage(WebDriver driver) {
		super(driver);
		
	}


	WebDriver driver;
	@FindBy(xpath="//span[@class='oxd-text oxd-text--span oxd-main-menu-item--name'][normalize-space()='PIM']")
	WebElement pim;
	
	
	@FindBy(xpath="//button[normalize-space()='Add']")
	WebElement addBtn;
	
	@FindBy(xpath="//input[@placeholder='First Name']")
	WebElement firstname;
	
	@FindBy(xpath="//input[@placeholder='Last Name']")
	WebElement lastname;
	
	@FindBy(xpath="//button[normalize-space()='Save']")
	WebElement saveBtn;
	
	@FindBy(xpath="//h6[@class='oxd-text oxd-text--h6 --strong']")
	WebElement message;
	
	//h6[@class='oxd-text oxd-text--h6 --strong']
	
	public boolean clickPim() throws InterruptedException {
		pim.click();
		Thread.sleep(1000);
		addBtn.click();
		Base b=new Base();
		String name=b.randomName();
		firstname.sendKeys(name);
		lastname.sendKeys(name);
		saveBtn.click();
		Thread.sleep(1000);
		boolean actual = message.isDisplayed();
		return actual;
		
	}
	

}
