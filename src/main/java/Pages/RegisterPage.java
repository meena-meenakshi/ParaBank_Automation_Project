package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPage {
WebDriver driver;

	public RegisterPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(linkText = "Register") private WebElement registerLink;
	@FindBy(id = "customer.firstName") private WebElement firstName;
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
	
	
	
}
