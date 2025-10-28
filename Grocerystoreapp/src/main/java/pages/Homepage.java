package pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Homepage 
{
public WebDriver driver;

public Homepage(WebDriver driver)
{
	this.driver=driver;
	PageFactory.initElements(driver, this);
	}
@FindBy(xpath = "//li[@class='nav-item dropdown']//a[@class='nav-link']")
WebElement admin;

@FindBy(xpath = "//li[@class='nav-item dropdown show']//a[2]")
WebElement logout;

@FindBy(xpath="//a[contains(@href,'admin/list-admin') and @class='small-box-footer']")WebElement adminusermoreinfo;

@FindBy(xpath="//h1[contains(text(),'Admin Users')]")WebElement AdminUser;

@FindBy(xpath="//div[contains(@class,'small-box') and .//p[contains(text(),'Manage News')]]//a[contains(@class,'small-box-footer')]")WebElement managenewsmoreinfo;

@FindBy(xpath="//h1[text()='Manage News']")WebElement managenews;

@FindBy(xpath="//p[contains(@class,'login-box-msg') and contains(text(),'Sign in')]")WebElement signinmessage;

public Homepage clickOnAdmin()
{
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	 wait.until(ExpectedConditions.elementToBeClickable(admin));
	admin.click();
	return this;
}
public GroceryLoginPage clickOnLogout()
{
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	 wait.until(ExpectedConditions.elementToBeClickable(logout));
	logout.click();
	return new GroceryLoginPage(driver);
}

public AdminUserPage clickonmoreinfo()
{
	adminusermoreinfo.click();
	return new AdminUserPage(driver);
}
public String validatemoreinfo()
{
	return AdminUser.getText();
}
public ManagenewsPage clicknewsmoreinfo()
{
	managenewsmoreinfo.click();
	return new ManagenewsPage(driver);
}
public String validatemanagenewsMoreinfo()
{
	return managenews.getText();
}
public String validatelogout()
{
	return signinmessage.getText();
}
}
