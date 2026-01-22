package TestScript;

import static org.testng.Assert.assertTrue;

import org.testng.annotations.Test;

import Pages.LoginPage;
import Utilities.ExcelUtility;

public class LoginTest extends BaseTest{

	@Test
	public void userInputWithValidCredentials() {
		LoginPage loginpage= new LoginPage(driver);
		String validUserName=ExcelUtility.getString(1, 0, "LoginPage");
		String validPassword=ExcelUtility.getString(1, 1, "LoginPage");
		loginpage.enterUserNameOnUserNameField(validUserName).enterPasswordOnPasswordField(validPassword).clickOnLoginInButton();
		boolean isHomePageAvailable=loginpage.isLoginSuccesfull();
		assertTrue(isHomePageAvailable, "user unable to login!with valid credentials");
		
	}
	@Test
	public void userInputWithValidUsernameInvalidPassword() {
		LoginPage loginpage= new LoginPage(driver);
		String validUserName=ExcelUtility.getString(1, 0, "LoginPage");
		String validPassword=ExcelUtility.getString(1, 3, "LoginPage");
		loginpage.enterUserNameOnUserNameField(validUserName).enterPasswordOnPasswordField(validPassword).clickOnLoginInButton();
		boolean isErrorDisplayed=loginpage.isErrorMessageDisplayed();
		assertTrue(isErrorDisplayed, "user able to login!with invalid credentials");
		
	}
	@Test
	public void userInputWithInvalidUsernameValidPassword() {
		LoginPage loginpage= new LoginPage(driver);
		String validUserName=ExcelUtility.getString(1, 2, "LoginPage");
		String validPassword=ExcelUtility.getString(1, 1, "LoginPage");
		loginpage.enterUserNameOnUserNameField(validUserName).enterPasswordOnPasswordField(validPassword).clickOnLoginInButton();
		boolean isErrorDisplayed=loginpage.isErrorMessageDisplayed();
		assertTrue(isErrorDisplayed, "user able to login!with invalid credentials");
		
	}
	@Test
	public void userInputWithInvalidUserNameAndInalidPassword() {
		LoginPage loginpage= new LoginPage(driver);
		String validUserName=ExcelUtility.getString(1, 2, "LoginPage");
		String validPassword=ExcelUtility.getString(1, 3, "LoginPage");
		loginpage.enterUserNameOnUserNameField(validUserName).enterPasswordOnPasswordField(validPassword).clickOnLoginInButton();
		boolean isErrorDisplayed=loginpage.isErrorMessageDisplayed();
		assertTrue(isErrorDisplayed, "user able to login!with invalid credentials");
		
	}
}
