package pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class logOutPage extends BasePage {
	public logOutPage(WebDriver driver) {
		super(driver);
		
	}
	@FindBy(xpath="//i[@class='oxd-icon bi-caret-down-fill oxd-userdropdown-icon']")
	WebElement usermenu;
	
	@FindBy(xpath="//a[normalize-space()='Logout']")
	WebElement logoutBtn;
	
	public void Menu()  {
		usermenu.click();
		//Thread.sleep(1000);
	}
	public boolean validateMessage() {
		Menu();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
	    try {
	        wait.until(ExpectedConditions.visibilityOf(logoutBtn));
	        return logoutBtn.isDisplayed();
	    } catch (Exception e) {
	        return false; // if element not visible within 5 seconds
	    }
	}

}
