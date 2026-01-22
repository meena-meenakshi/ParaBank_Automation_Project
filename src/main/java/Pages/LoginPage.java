package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Utilities.WaitUtility;


public class LoginPage {

	WebDriver driver;

	public LoginPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath = "//input[@name='username']")private WebElement userName;
	@FindBy(xpath = "//input[@name='password']")private WebElement passWord;
	@FindBy(xpath = "//input[@class='button']")private WebElement loginButton;
	@FindBy(xpath = "//*[@id=\"rightPanel\"]/h1")private WebElement errorMsg;
	@FindBy(xpath = "//h2[contains(text(),'Account Services')]")private WebElement accountservicesInHome;
	

	
	public LoginPage clickOnLoginInButton() {
		WaitUtility.waitForElementTobeClickable(driver, loginButton);
		loginButton.click();
		return this;
			}
		
	public LoginPage enterPasswordOnPasswordField(String pass) {
			
		passWord.sendKeys(pass);
			return this;
			
		}
		
		public LoginPage enterUserNameOnUserNameField(String user) {
			
			userName.sendKeys(user);
			return this;
			
		}
	public	boolean isLoginSuccesfull() {
		return	accountservicesInHome.isDisplayed();
		}
	public boolean isErrorMessageDisplayed() {
		return errorMsg.isDisplayed();
	}
	
}
