package testscript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import automationTestCase.TestngBaseGrocerry;
import constants.Constant;
import pages.GroceryLoginPage;
import pages.Homepage;
import pages.ManagenewsPage;
import utilities.ExcelUtilitiy;

public class ManagenewsTest extends TestngBaseGrocerry
{
	@Test(description="User is trying to add new News")
public void verifywhetherUserisabletoAddnewNews() throws IOException 
{
	String userNameValue =ExcelUtilitiy.getStringData(1,0,"LoginPage");
	String passwordValue = ExcelUtilitiy.getStringData(1,1,"LoginPage");
	
	GroceryLoginPage loginpage=new GroceryLoginPage(driver);
	loginpage.enterUsernameField(userNameValue).enterPasswordField(passwordValue);
	
	Homepage managenews=new Homepage(driver);
	managenews=loginpage.enterLoginField();
	managenews.clicknewsmoreinfo();
	
	ManagenewsPage grocerynews = new ManagenewsPage(driver);
	String newgrocerynews =ExcelUtilitiy.getStringData(0,0,"ManageNews");
     grocerynews.clicknew();
	grocerynews.enternews(newgrocerynews);
     grocerynews.clicksave();
    
     boolean validatenewNews= grocerynews.Validatenewscreated();
	Assert.assertTrue(validatenewNews, Constant.verifywhetherUserisabletoAddnewNews);
}
	@Test(description="User is trying to search new News")
	public void verifywhetherUserisabletoSearchnewNews() throws IOException 
	{
		String userNameValue =ExcelUtilitiy.getStringData(1,0,"LoginPage");
		String passwordValue = ExcelUtilitiy.getStringData(1,1,"LoginPage");
		
		GroceryLoginPage loginpage=new GroceryLoginPage(driver);
		loginpage.enterUsernameField(userNameValue).enterPasswordField(passwordValue);
		
		Homepage managenews=new Homepage(driver);
		managenews=loginpage.enterLoginField();
		managenews.clicknewsmoreinfo();
		
		ManagenewsPage grocerynews = new ManagenewsPage(driver);
		grocerynews.clicksearch();
		String searchgrocerynews =ExcelUtilitiy.getStringData(1,0,"ManageNews");
		grocerynews.entersearchnews(searchgrocerynews);
		grocerynews.clicksearchoption();
		boolean searchnews = grocerynews.Validatesearchnews();
		Assert.assertTrue(searchnews, Constant.verifywhetherUserisabletoSearchnewNews);
	}
}