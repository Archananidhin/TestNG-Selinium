package testscript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import automationTestCase.TestngBaseGrocerry;
import pages.GroceryLoginPage;
import pages.Homepage;
import utilities.ExcelUtilitiy;

public class HomeTest extends TestngBaseGrocerry 
{
	Homepage logout ;//reference created
	@Test(description="User is trying to logout from the webpage")
	public void validateUserLogout() throws IOException
{
		String userNameValue =ExcelUtilitiy.getStringData(1,0,"LoginPage");
String passwordValue = ExcelUtilitiy.getStringData(1,1,"LoginPage");
GroceryLoginPage loginpage=new GroceryLoginPage(driver);
loginpage.enterUsernameField(userNameValue).enterPasswordField(passwordValue);//chaining
//Homepage logout =new Homepage(driver);
logout=loginpage.enterLoginField().clickOnAdmin();
	loginpage=logout.clickOnLogout();
	String expected="Sign in to start your session";
	String actual=logout.validatelogout();
	Assert.assertEquals(actual, expected,"User is not able to logout");
}
}	