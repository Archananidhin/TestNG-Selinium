package utilities;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class Pageutility {
	public void selectDragDropWithValue(WebElement element, String value) {
		Select object=new Select(element);
		object.selectByValue(value);
	}
	public void selectDragDropbyVisibleText(WebElement element, String text) {
		Select object=new Select(element);
		object.selectByVisibleText(text);
	}
	public void selectDragDropbyIndex(WebElement element, int index) {
		Select object=new Select(element);
		object.selectByIndex(index);
	}
	public void enterText(WebElement element, String text) {
        element.clear();
        element.sendKeys(text);
    } 
	public String getElementText(WebElement element) {
        return element.getText();
    }
	 public void clickRadioButton(WebElement element) {
	        if (!element.isSelected()) {
	            element.click();
	        }
	    }
	 public void clickCheckBox(WebElement element) {
	        if (!element.isSelected()) {
	            element.click();
	        }
	    }
}
