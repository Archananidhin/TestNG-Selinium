package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utilities.Waitutility;

public class GroceryLoginPage
{
public WebDriver driver;

public GroceryLoginPage(WebDriver driver)
{
	this.driver = driver;
	PageFactory.initElements(driver, this);
}
@FindBy(name="username")WebElement username;
@FindBy(name="password")WebElement password;
@FindBy(xpath="//button[@type='submit']")WebElement login;
@FindBy(xpath="//p[text()='Admin Users']")WebElement adminblock;
//@FindBy(xpath="//b[text()='7rmart supermarket']")WebElement text;
@FindBy(xpath = "//div[contains(@class,'alert-danger')]")WebElement invalidLoginAlert;
Waitutility wait=new Waitutility();

public GroceryLoginPage enterUsernameField(String userNameValue)
{
	username.sendKeys(userNameValue);
	return this;
}
public  GroceryLoginPage enterPasswordField(String passwordValue)
{
	password.sendKeys(passwordValue);
	return this;
}
public Homepage enterLoginField()
{
	wait.waitUntilElementToBeClickable(driver, login);
	login.click();
	return new Homepage(driver);
}
public boolean validatelogin()
{
	return adminblock.isDisplayed();
}
/*public String istitledisplayed()
{
	return text.getText();
}*/
public boolean validateinvaliduserlogin()
{
	return invalidLoginAlert.isDisplayed();
}
}
