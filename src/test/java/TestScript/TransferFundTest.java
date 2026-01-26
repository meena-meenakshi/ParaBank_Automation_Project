package TestScript;

import static org.testng.Assert.assertTrue;

import org.testng.annotations.Test;

import Pages.LoginPage;
import Pages.TransferFundPage;
import Utilities.ExcelUtility;

public class TransferFundTest extends BaseTest{
	@Test
	
	public void verifyUserAbleToTransferFunds() {
		
		LoginPage loginpage= new LoginPage(driver);
		String validUserName=ExcelUtility.getString(1, 0, "LoginPage");
		String validPassword=ExcelUtility.getString(1, 1, "LoginPage");
		loginpage.enterUserNameOnUserNameField(validUserName).enterPasswordOnPasswordField(validPassword).clickOnLoginInButton();
		String amount= ExcelUtility.getString(1,0 , "TransferFundPage");
		String FromAccount= ExcelUtility.getString(1, 1, "TransferFundPage");
		String ToAccount= ExcelUtility.getString(1, 2, "TransferFundPage");
		TransferFundPage transferfund= new TransferFundPage(driver);
		transferfund.clickOnTransferFundsLink();
		transferfund.enterTheAmountonAmountField(amount);
		transferfund.selectFromAccount(FromAccount);
		transferfund.selectToAccount(ToAccount).clickOnTransferAmountButton();
		boolean isTranferSuccesful= transferfund.verifyAmmountSuccesfullyTransfered();
		assertTrue(isTranferSuccesful,"error occured!user not able to tranfer fund successfully!");
		
	}
	
	public void verifyUserAbleToTransferWithZerAmount() {
		
		
	}

	public void verifyUserAbleToTransferWithInsufficientBalance() {
		
	}
}
