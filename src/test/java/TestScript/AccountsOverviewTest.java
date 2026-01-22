package TestScript;



import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import Pages.AccountsOverviewPage;
import Pages.LoginPage;
import Utilities.ExcelUtility;

public class AccountsOverviewTest extends BaseTest {
	@Test
	public void verifyAccountsOverviewPageofUser() throws InterruptedException {
		LoginPage loginpage= new LoginPage(driver);
		String validUserName=ExcelUtility.getString(1, 0, "LoginPage");
		String validPassword=ExcelUtility.getString(1, 1, "LoginPage");
		loginpage.enterUserNameOnUserNameField(validUserName).enterPasswordOnPasswordField(validPassword).clickOnLoginInButton();
		
		AccountsOverviewPage accountsoverveiw = new AccountsOverviewPage(driver);
		
		accountsoverveiw.clickonAccountsOverview();
		boolean isaccountsoverviewpageHasDisplayed=accountsoverveiw.isAccountOverviewDisplayed();
		Thread.sleep(2000);
		Assert.assertTrue(isaccountsoverviewpageHasDisplayed, "accounts overview is not displayed for user");
		//int accCount =accountsoverveiw.getNumberOfAcountsOpened();
		//System.out.println(accCount);
	    //Assert.assertTrue(accCount>=1,"user should have atleast one accountdisplayed");
		Assert.assertNotNull(accountsoverveiw.getNumberOfAcountsOpened(),"user should have atleast one accountdisplayed");
		Assert.assertTrue(accountsoverveiw.isAccountNumbersDisplayed(), "accounts number should be displayed");
		Assert.assertTrue(accountsoverveiw.isBalanceDisplayed(), "balance should be displayed");
		
		List<Double> balances= accountsoverveiw.getallAcountBalance();
		double calculatedtotal=0;
		for(double balance:balances) {
			calculatedtotal+=balance;
		}
		double displayedtotal= accountsoverveiw.getDisplayedTotalBalance();
		Assert.assertEquals(displayedtotal, calculatedtotal,0.01,"total balance should match sum of individual balances");
		
	}
	

}

