package testscript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import automationTestCase.TestngBaseGrocerry;
import constants.Constant;
import pages.GroceryLoginPage;
import pages.Homepage;
import utilities.ExcelUtilitiy;


public class Logintest extends TestngBaseGrocerry
{
	Homepage home;
@Test(priority=1,description="User is trying to login with valid credentials",groups= {"Smoke"})
	public void validateUserloginWithValidcredentials() throws IOException
	{
		String userNameValue =ExcelUtilitiy.getStringData(1,0,"LoginPage");
	String passwordValue = ExcelUtilitiy.getStringData(1,1,"LoginPage");
	GroceryLoginPage loginpage=new GroceryLoginPage(driver);
	loginpage.enterUsernameField(userNameValue).enterPasswordField(passwordValue);
	home=loginpage.enterLoginField();
	boolean validate1 =loginpage.validatelogin();
	Assert.assertTrue(validate1,Constant.validateloginwithvalidcredential);
	//Assert.assertFalse(validate1, "User is able to login with valid credentials");
	}
@Test(priority=3,description="User is trying to login with valid username and invalid password",retryAnalyzer=retry.Retry.class)
public void validateUserloginWithValidusenameinvalidpassword() throws IOException
{
	String userNameValue =ExcelUtilitiy.getStringData(2,0,"LoginPage");
String passwordValue = ExcelUtilitiy.getStringData(2,1,"LoginPage");
GroceryLoginPage loginpage=new GroceryLoginPage(driver);
loginpage.enterUsernameField(userNameValue).enterPasswordField(passwordValue).enterLoginField();
/*String expected ="7rmart supermarket";
String actual =loginpage.istitledisplayed();
Assert.assertEquals(actual, expected,"user was able to login with valid credential");*/
boolean validateinvalid = loginpage.validateinvaliduserlogin();
Assert.assertTrue(validateinvalid, Constant.validateUserloginWithValidusenameinvalidpassword);
}
@Test(priority=2,description="User is trying to login with invalid username and valid password",groups= {"Smoke"})
public void validateUserloginWithInValidusenamevalidpassword() throws IOException
{
	String userNameValue =ExcelUtilitiy.getStringData(3,0,"LoginPage");
String passwordValue = ExcelUtilitiy.getStringData(3,1,"LoginPage");
GroceryLoginPage loginpage=new GroceryLoginPage(driver);
loginpage.enterUsernameField(userNameValue).enterPasswordField(passwordValue).enterLoginField();
boolean validateinvalid = loginpage.validateinvaliduserlogin();
Assert.assertTrue(validateinvalid, Constant.validateUserloginWithInValidusenamevalidpassword);
}
@Test(priority=4,description="User is trying to login with invalid username and invalid password",groups= {"Smoke"},dataProvider="loginProvider")
public void validateUserloginWithInValidusenameInvalidpassword(String userNameValue,String passwordValue) throws IOException
{
	//String userNameValue =ExcelUtilitiy.getStringData(4,0,"LoginPage");
//String passwordValue = ExcelUtilitiy.getStringData(4,1,"LoginPage");
GroceryLoginPage loginpage=new GroceryLoginPage(driver);
loginpage.enterUsernameField(userNameValue).enterPasswordField(passwordValue).enterLoginField();
boolean validateinvalid = loginpage.validateinvaliduserlogin();
Assert.assertTrue(validateinvalid, Constant.validateUserloginWithInValidusenameInvalidpassword);

}
@DataProvider(name = "loginProvider")
public Object[][] getDataFromDataProvider() throws IOException {

return new Object[][] { new Object[] { "admin", "admin22" }, new Object[] { "admin123", "123" },
// new Object[] {ExcelUtility.getStringData(3,
// 0,"Login"),ExcelUtility.getStringData(3,1 ,"Login")}
};
}
}
