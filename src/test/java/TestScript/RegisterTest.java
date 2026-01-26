package TestScript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import Pages.RegisterPage;
import Utilities.ExcelUtility;

public class RegisterTest extends BaseTest {
	
	
	@Test
	public void registerUserWithValidCredentials() throws InterruptedException, IOException {
	
		RegisterPage registerPage= new RegisterPage(driver);
		
		String firstname=ExcelUtility.getString(0, 1, "RegisterPage");
		String inputlasName =ExcelUtility.getString(1, 1, "RegisterPage");
		String inputaddress =ExcelUtility.getString(2, 1, "RegisterPage");
		String inputcity=ExcelUtility.getString(3, 1, "RegisterPage");
		String inputstate=ExcelUtility.getString(4, 1, "RegisterPage");
		String inputzip=ExcelUtility.getString(5, 1, "RegisterPage");
		String inputphone=ExcelUtility.getString(6, 1, "RegisterPage");
		String inputssn=ExcelUtility.getString(7, 1, "RegisterPage");
		String inputuserName=ExcelUtility.getString(8, 1, "RegisterPage");
		String inputpassword= ExcelUtility.getString(9, 1, "RegisterPage");
		String inputconfirmPassword=ExcelUtility.getString(10, 1, "RegisterPage");
		
		registerPage.openRegisterPage();
		Thread.sleep(30);
		registerPage.enterBasicDetailsOnRegisterFields(firstname, inputlasName, inputaddress, inputcity, inputstate, inputzip, inputphone, inputssn);
		registerPage.enterLoginDetails(inputuserName, inputpassword, inputconfirmPassword);
		registerPage.clickOnRegisterButton();
		Thread.sleep(30);
		Assert.assertTrue(registerPage.isRegistrationSuccesfull(),"Registration should be succesfull");
	}
	
	@Test
	
	public void verifyUserRegisterWithExistingUsername() {
		
	}
	public void mandatoryFieldValidation() {
		
	}
	}

