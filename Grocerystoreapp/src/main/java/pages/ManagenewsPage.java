package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utilities.Pageutility;

public class ManagenewsPage 
{
	public WebDriver driver;

	public ManagenewsPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath="//a[contains(@href,'admin/news/add')]")WebElement newnews;
	@FindBy(xpath = "//textarea[@id='news']")WebElement newsTextarea;
	@FindBy(xpath = "//button[contains(text(),'Save')]")WebElement saveButton;
	@FindBy(xpath = "//div[contains(@class,'alert-success')]")WebElement successAlert;
	@FindBy(xpath = "//a[contains(text(),'Search')]") WebElement searchButton;
	@FindBy(xpath = "//input[@name='un']")WebElement titleField;
	@FindBy(xpath = "//button[@name='Search']")WebElement search;
	@FindBy(xpath = "//th[contains(text(),'News')]")WebElement newsHeader;

	Pageutility page= new Pageutility();
	
public void clicknew()
{
	newnews.click();
}
/*public void enternews(String grocerrynews)
{
	newsTextarea.clear();
	newsTextarea.sendKeys(grocerrynews);
}*/
public void enternews(String grocerrynews)
{
    page.enterText(newsTextarea, grocerrynews);
}
public void clicksave()
{
	saveButton.click();
}
public boolean Validatenewscreated()
{
	return successAlert.isDisplayed();
}
public void clicksearch()
{
	searchButton.click();
}
public void entersearchnews(String searchnews)
{
	titleField.clear();
	titleField.sendKeys(searchnews);
}
public void clicksearchoption()
{
	search.click();
}
public boolean Validatesearchnews()
{
	return newsHeader.isDisplayed();
}
}
