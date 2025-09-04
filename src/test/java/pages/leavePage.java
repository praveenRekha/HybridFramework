package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class leavePage extends BasePage{
	public leavePage(WebDriver driver) {
		super(driver);
		
	}


	WebDriver driver;
	@FindBy(xpath="//span[@class='oxd-text oxd-text--span oxd-main-menu-item--name'][normalize-space()='Leave']")
	WebElement leave;
	
	@FindBy(xpath="//h5[normalize-space()='Leave List']")
	WebElement message;
	
	public boolean clickLeave() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement leaveListHeader = wait.until(
			    ExpectedConditions.visibilityOf(leave));
		leaveListHeader.click();
		boolean actual = message.isDisplayed();
			return actual;
	}
	
}
