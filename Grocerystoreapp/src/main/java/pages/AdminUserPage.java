package pages;

//import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.Select;
import utilities.Pageutility;

public class AdminUserPage
{
public WebDriver driver;

public AdminUserPage(WebDriver driver)
{
	this.driver=driver;
	PageFactory.initElements(driver, this);
}
@FindBy(xpath="//a[@class='btn btn-rounded btn-danger']")WebElement newuser;
@FindBy(id="username")WebElement usernameField;
@FindBy(id="password")WebElement passwordField;
@FindBy(id="user_type")WebElement userTypeDropdown;
@FindBy(name="Create")WebElement saveButton;
@FindBy(xpath="//a[contains(text(),' Search')]")WebElement searchButton;
@FindBy(id="un")WebElement searchUsernamefield;
@FindBy(id="ut")WebElement searchusertypeDropdown;
@FindBy(name="Search")WebElement searchbutton;
@FindBy(xpath="//a[contains(@class,'btn-warning') and contains(text(),'Reset')]")WebElement resetbutton;
@FindBy(xpath="//div[contains(@class,'alert-success')]")WebElement alert;
@FindBy(xpath="//h4[contains(text(),'Search Admin Users')]")WebElement searchuser;
@FindBy(xpath="//h1[contains(text(),'Admin Users')]")WebElement adminuserheading;

Pageutility page =new Pageutility();

public AdminUserPage clickonnew()
{
	newuser.click();
	return this;
}
public AdminUserPage enterUsername(String newusername)
{
    usernameField.clear();
    usernameField.sendKeys(newusername);
	return this;
}
public AdminUserPage enterPassword(String newpassword)
{
    passwordField.clear();
    passwordField.sendKeys(newpassword);
	return this;
}

public void selectUserType(String userType)
{
	page.selectDragDropbyIndex(userTypeDropdown, 1);
}
public void clickSave() 
{
    saveButton.click();
}
public void clickSearch() 
{
    searchButton.click();
}
public void entersearchusername(String newusername) 
{
    searchUsernamefield.clear();
    searchUsernamefield.sendKeys(newusername);
}
/*public void selectsearchusertype()
{
    Select select = new Select(searchusertypeDropdown);
    select.selectByIndex(1);
}*/
public void selectsearchusertype(String userType)
{
    page.selectDragDropbyVisibleText(searchusertypeDropdown, userType);
}

public void clicksearch()
{
	searchbutton.click();
}
public void clickreset()
{
	resetbutton.click();
}
public boolean validatenew()
{
	return alert.isDisplayed();
}
public boolean validatesearch()
{
	return searchuser.isDisplayed();
}
public String validatereset()
{
	return adminuserheading.getText();
}

}
