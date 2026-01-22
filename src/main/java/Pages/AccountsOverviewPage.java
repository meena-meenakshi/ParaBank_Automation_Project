package Pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Utilities.WaitUtility;

public class AccountsOverviewPage {
	
	WebDriver driver;
	
	public AccountsOverviewPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(linkText = "Accounts Overview")private WebElement accountsOverviewLink;
	@FindBy(xpath = "//*[@id=\"accountTable\"]//tbody/tr")private List<WebElement> accountRows;
	@FindBy(xpath = "//*[@id=\"accountTable\"]//tbody/tr/td[1]/a")private List<WebElement> accountNumbers;
	@FindBy(xpath = "//*[@id=\"accountTable\"]//tbody/tr[not(td/b[text()='Total'])]/td[2]")private List<WebElement> balances;
	@FindBy(xpath = "//b[text()='Total']/ancestor::tr/td[2]/b")private WebElement totalBalance;
	@FindBy(xpath = "//h1[contains(text(),'Accounts Overview')]")private WebElement accountsOverviewText;
	
	
	public AccountsOverviewPage clickonAccountsOverview() {
		accountsOverviewLink.click();
		return this;
	}
	
	public boolean isAccountOverviewDisplayed() {
		WaitUtility.waitForElement(driver, accountsOverviewText);
		return accountsOverviewText.isDisplayed();
	}
	public int getNumberOfAcountsOpened() {
		return accountRows.size();
	}
	public boolean isAccountNumbersDisplayed() {
		
		return accountNumbers.size()>0;
	}
	public boolean isBalanceDisplayed() {
		return balances.size()>0;
	}
	public List<Double> getallAcountBalance(){
		List<Double> balancelist= new ArrayList<Double>();
		for(WebElement balance:balances) {
			String value= balance.getText().replaceAll("[^0-9.]", "");
			balancelist.add(Double.parseDouble(value));
			
		}
		return balancelist;
	}
	public double getDisplayedTotalBalance(){
				String value= totalBalance.getText().replaceAll("[^0-9.]", "");
				return Double.parseDouble(value);
				
			
			
	}
	
}
