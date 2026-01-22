package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import Utilities.WaitUtility;

public class OpenNewAccountPage {
	WebDriver driver;
	
	public OpenNewAccountPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
@FindBy(linkText = "Open New Account" )private WebElement openNewAccountLink;
@FindBy(xpath = "//select[@id='type']")private WebElement accountTypeDropDown;
@FindBy(xpath = "//input[@value='Open New Account']")private WebElement openNewAccountButton;
@FindBy(xpath ="//h1[contains(text(),'Account Opened!')]")private WebElement accountOpenedSuccesMessage;

public OpenNewAccountPage clickOnOpenNewAccountLink() {
	WaitUtility.waitForElementTobeClickable(driver, openNewAccountLink);
	openNewAccountLink.click();
	return this;
}
public OpenNewAccountPage selectAccountType() {
	Select select= new Select(accountTypeDropDown);
	WaitUtility.waitForelementSelectionStateToBe(driver, accountTypeDropDown);
	select.selectByValue("1");
	return this;
}
public OpenNewAccountPage clickOnOpenNewAccountButton() {
	Actions action = new Actions(driver);
	WaitUtility.waitForElementTobeClickable(driver, openNewAccountButton);
	action.moveToElement(openNewAccountButton).click().build().perform();;
	return this;
}
public boolean isAccountOpeningSuccesfull() {
	WaitUtility.waitForElement(driver, accountOpenedSuccesMessage);
	return accountOpenedSuccesMessage.isDisplayed();
}
}
