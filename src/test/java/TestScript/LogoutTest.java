package TestScript;

import static org.testng.Assert.assertTrue;
import org.testng.annotations.Test;

import Pages.LogoutPage;

public class LogoutTest extends BaseTest {
	@Test
	
	public void verifyUserAbleToLogOutSuccessfully() {
		LogoutPage logout = new LogoutPage(driver);
		logout.clickonLogout();
		assertTrue(logout.isLoginPageDisplayed(), "user should be able to logout and redirected to loging page after logout");
	}

	@Test
	
	public void verifySessionIsInvalidAfterLogout() {
		LogoutPage logout = new LogoutPage(driver);
		logout.clickonLogout();
		driver.navigate().back();
		assertTrue(logout.isLoginPageDisplayed(),"user should not be able to access application after logout");
		
	}
	
}
