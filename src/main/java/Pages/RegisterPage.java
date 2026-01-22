package Pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Utilities.WaitUtility;

public class RegisterPage {
WebDriver driver;

	public RegisterPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(linkText = "Register") private WebElement registerLink;
	@FindBy(xpath = "//*[@id=\"customer.firstName\"]") private WebElement firstName;
	@FindBy(id = "customer.lastName") private WebElement lasName;
	@FindBy(id = "customer.address.street") private WebElement address;
	@FindBy(id = "customer.address.city") private WebElement city;
	@FindBy(id = "customer.address.state") private WebElement state;
	@FindBy(id = "customer.address.zipCode") private WebElement zip;
	@FindBy(id = "customer.phoneNumber") private WebElement phone;
	@FindBy(id = "customer.ssn") private WebElement ssn;
	@FindBy(id = "customer.username") private WebElement userName;
	@FindBy(id = "customer.password") private WebElement password;
	@FindBy(id = "repeatedPassword") private WebElement confirmPassword;
	@FindBy(xpath = "//input[@value='Register']") private WebElement registerButton;
	@FindBy(xpath = "//*[@class=\"error\"]") private WebElement mandatoryFieldError;
	@FindBy(xpath = "//*[contains(text(),'Passwords did not match')]") private WebElement passwordMissMatchError;
	@FindBy(xpath = "//h1[contains(text(),'Welcome')]") private WebElement succesMessage;

	
	public RegisterPage openRegisterPage() {
		WaitUtility.waitForElementTobeClickable(driver, registerLink);
		registerLink.click();
		return this;
	}
	public RegisterPage enterBasicDetailsOnRegisterFields(String fn,String ln,String addr,String cit,String st,String zipcode,String phnno,String ssno) throws InterruptedException {
	
		if(!firstName.isDisplayed()) {
			throw new RuntimeException("firstname field not displayed");
		}
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].focus()", firstName);
		firstName.clear();
	    js.executeScript("arguments[0].value=arguments[1];", firstName,fn);
	   
		lasName.sendKeys(ln);
		address.sendKeys(addr);
		city.sendKeys(cit);
		state.sendKeys(st);
		zip.sendKeys(zipcode);
		phone.sendKeys(phnno);
		ssn.sendKeys(ssno);
		
		
		return this;
	}
	public RegisterPage enterLoginDetails(String usr,String pass,String cpass) {
		
		userName.sendKeys(usr);
		password.sendKeys(pass);
		confirmPassword.sendKeys(cpass);
		return this;
	}
	public RegisterPage clickOnRegisterButton() {
		WaitUtility.waitForElementTobeClickable(driver, registerButton);
		registerButton.click();
		return this;
	}
	public boolean isMandatoryErrorDisplayed() {
		return mandatoryFieldError.isDisplayed();
	}
	public boolean isPasswordMissMatchErrorDisplayed() {
		return passwordMissMatchError.isDisplayed();
	}
	public boolean isRegistrationSuccesfull() {
		return succesMessage.isDisplayed();
	}
	
}
