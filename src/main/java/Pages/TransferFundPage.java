package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import Utilities.WaitUtility;

public class TransferFundPage {
	
	WebDriver driver;
	public TransferFundPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}

	@FindBy(linkText = "Transfer Funds") private WebElement transfurFundsLink;
	@FindBy(xpath = "//input[@id='amount']") private WebElement amountField;
	@FindBy(xpath = "//select[@id='fromAccountId']")private WebElement fromAccountDropDown;
	@FindBy(xpath = "//select[@id='toAccountId']")private WebElement toAccountDropDown;
	@FindBy(xpath = "//h1[contains(text(),'Transfer Complete!')]")private WebElement  ammountTransferSuccesfullyMsg;
	@FindBy(xpath = "//input[@value='Transfer']")private WebElement transferAmountButton;
	
	public TransferFundPage  clickOnTransferFundsLink() {
		WaitUtility.waitForElementTobeClickable(driver, transfurFundsLink);
		transfurFundsLink.click();
		return this;
	}
	
	public TransferFundPage enterTheAmountonAmountField(String amount) {
		WaitUtility.waitForElement(driver, amountField);
		amountField.sendKeys(amount);
		return this;
	}
	public TransferFundPage selectFromAccount(String fromAccount) {
		WaitUtility.waitForelementSelectionStateToBe(driver, fromAccountDropDown);
		Select select = new Select(fromAccountDropDown);
		select.selectByValue(fromAccount);
		return this;
	}
	public TransferFundPage selectToAccount(String toAccount) {
		WaitUtility.waitForelementSelectionStateToBe(driver, toAccountDropDown);
		Select select = new Select(toAccountDropDown);
		select.selectByValue(toAccount);
		return this;
	}
	public TransferFundPage  clickOnTransferAmountButton() {
		WaitUtility.waitForElementTobeClickable(driver, transferAmountButton);
		transferAmountButton.click();
		return this;
	}
	
	public boolean verifyAmmountSuccesfullyTransfered() {
		WaitUtility.waitForElement(driver, ammountTransferSuccesfullyMsg);
		return ammountTransferSuccesfullyMsg.isDisplayed();
	}
}
