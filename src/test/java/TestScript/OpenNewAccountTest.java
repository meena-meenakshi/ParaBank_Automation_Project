package TestScript;

import static org.testng.Assert.assertTrue;

import org.testng.annotations.Test;

import Pages.LoginPage;
import Pages.OpenNewAccountPage;
import Utilities.ExcelUtility;

public class OpenNewAccountTest extends BaseTest {
	
	@Test
	
	public void verifyUserAbleToOpenNewAccount() throws InterruptedException {
		
		LoginPage loginpage= new LoginPage(driver);
		String validUserName=ExcelUtility.getString(1, 0, "LoginPage");
		String validPassword=ExcelUtility.getString(1, 1, "LoginPage");
		loginpage.enterUserNameOnUserNameField(validUserName).enterPasswordOnPasswordField(validPassword).clickOnLoginInButton();
		
		OpenNewAccountPage newaccountpage= new OpenNewAccountPage(driver);
		newaccountpage.clickOnOpenNewAccountLink();
		Thread.sleep(2000);
		newaccountpage.selectAccountType();
		newaccountpage.clickOnOpenNewAccountButton();
		boolean isAccountOpenSuccesfullMessageDisplayed=newaccountpage.isAccountOpeningSuccesfull();
		Thread.sleep(20000);
		assertTrue(isAccountOpenSuccesfullMessageDisplayed,"user unable to open new account");
		
	}

}
