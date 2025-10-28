package testscript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import automationTestCase.TestngBaseGrocerry;
import constants.Constant;
import pages.AdminUserPage;
import pages.GroceryLoginPage;
import pages.Homepage;
import utilities.ExcelUtilitiy;
import utilities.RandomDataUtility;

public class AdminUserTest extends TestngBaseGrocerry
{
	@Test(description="User is trying to add new user details")
	public void verifyWhetherUserisabletoAddNewuser() throws IOException
	{
		String userNameValue =ExcelUtilitiy.getStringData(1,0,"LoginPage");
		String passwordValue = ExcelUtilitiy.getStringData(1,1,"LoginPage");
		
		GroceryLoginPage loginpage=new GroceryLoginPage(driver);
		loginpage.enterUsernameField(userNameValue).enterPasswordField(passwordValue);
		
		Homepage adminuser=new Homepage(driver);
		adminuser=loginpage.enterLoginField();
		adminuser.clickonmoreinfo();
		
		RandomDataUtility randomutility = new RandomDataUtility();
		String newusername =randomutility.randomusername();
		String newpassword = randomutility.randompassword();
		
		AdminUserPage newuser=new AdminUserPage(driver);
		newuser.clickonnew().enterUsername(newusername).enterPassword(newpassword);
		
		/*String newusername =ExcelUtilitiy.getStringData(1,0,"Adminuser");
		String newpassword =ExcelUtilitiy.getStringData(1,1,"Adminuser");
		newuser.enterUsername(newusername);
		newuser.enterPassword(newpassword);*/
		newuser.selectUserType("");
		newuser.clickSave();
		
		boolean validatenewuser = newuser.validatenew();
		Assert.assertTrue(validatenewuser, Constant.verifyWhetherUserisabletoAddNewuser);
	}
	
	@Test(description="user is trying to search new user")
	public void verifyWhetherUserisabletoSearchNewuser() throws IOException
	{
		String userNameValue =ExcelUtilitiy.getStringData(1,0,"LoginPage");
		String passwordValue = ExcelUtilitiy.getStringData(1,1,"LoginPage");
		
		GroceryLoginPage loginpage=new GroceryLoginPage(driver);
		loginpage.enterUsernameField(userNameValue).enterPasswordField(passwordValue);
		
		Homepage adminuser=new Homepage(driver);
		adminuser=loginpage.enterLoginField();
		adminuser.clickonmoreinfo();
		
		RandomDataUtility randomutility = new RandomDataUtility();
		String newusername =randomutility.randomusername();
		//String newusername =ExcelUtilitiy.getStringData(1,0,"Adminuser");
		
		AdminUserPage newuser=new AdminUserPage(driver);
		newuser.clickSearch();
		newuser.entersearchusername(newusername);
		//newuser.enterUsername(newusername);
		newuser.selectsearchusertype("Staff");
		newuser.clicksearch();
		
		boolean validatesearchuser = newuser.validatesearch();
		Assert.assertTrue(validatesearchuser, Constant.verifyWhetherUserisabletoSearchNewuser);
	}
	
	@Test(description="User is trying to reset on adminuser")
public void verifyWhetherUserisabletoReset() throws IOException
{
	String userNameValue =ExcelUtilitiy.getStringData(1,0,"LoginPage");
	String passwordValue = ExcelUtilitiy.getStringData(1,1,"LoginPage");
	
	GroceryLoginPage loginpage=new GroceryLoginPage(driver);
	loginpage.enterUsernameField(userNameValue).enterPasswordField(passwordValue);
	
	Homepage adminuser=new Homepage(driver);
	adminuser =loginpage.enterLoginField();
	adminuser.clickonmoreinfo();
	
	AdminUserPage newuser=new AdminUserPage(driver);
	newuser.clickreset();
	String expected="Admin Users";
	String actual=newuser.validatereset();
	Assert.assertEquals(actual, expected,Constant.verifyWhetherUserisabletoReset);
}
	
}
