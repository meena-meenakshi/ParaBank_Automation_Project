package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LogoutPage {
	WebDriver driver;

	public LogoutPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(linkText = "Log Out")private WebElement logoutLink;
	@FindBy(xpath = "//input[@name='username']")private WebElement userNamefield;

public LogoutPage clickonLogout() {
	logoutLink.click();
	return this;
}
public boolean isLoginPageDisplayed() {
	return userNamefield.isDisplayed();
}

}