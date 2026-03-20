package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BasePage {
    protected WebDriver driver;
    protected WebDriverWait wait;

    public BasePage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait   = wait;  // ← THIS LINE IS MISSING in your code
        PageFactory.initElements(driver, this);
    }
    
    protected void clickElement(WebElement element ) {
    	wait.until(ExpectedConditions.elementToBeClickable(element)).click();
    }
    
    protected String getText(WebElement element) {
    	return wait.until(ExpectedConditions.visibilityOf(element)).getText();
    }
    
    protected void clearAndType(WebElement element, String value) {
    	wait.until(ExpectedConditions.visibilityOf(element)).clear();
    	element.sendKeys(value);
    }
    
    protected String getAttribute(WebElement element, String attribute) {
    	wait.until(ExpectedConditions.visibilityOf(element));
    	return element.getAttribute(attribute);
    }
    
    protected boolean isElementVisiable(By locator) {
    	try {
    		return wait.until(ExpectedConditions
    				.visibilityOfElementLocated(locator)).isDisplayed();
    	}
    	catch(Exception e) {
    		return false;
    	}
    }
    
    protected boolean isElementVisible(WebElement element) {
    	try {
    		return wait.until(ExpectedConditions.visibilityOf(element)).isDisplayed();
    	}
    	catch(Exception e) {
    		return false;
    	}
    }
    
    protected void selectCheckbox(WebElement checkbox) {
    	if(!checkbox.isSelected()) {
    		checkbox.click();
    	}
    }
    
    protected void enterText(WebElement element, String value) {
    	wait.until(ExpectedConditions.visibilityOf(element)).sendKeys(value);
    }
    
    protected boolean isEnabled(WebElement element) {
    	return wait.until(ExpectedConditions.visibilityOf(element)).isEnabled();
    }
    
    protected Select selectElement(WebElement element) {
    	Select select= new Select(element);
    	return select;
    }
    
    protected void clickLocator(By locator) {
    	wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }
    
    protected String getTextByLocator(By locator) {
    	WebElement element = driver.findElement(locator);
    	return wait.until(ExpectedConditions.visibilityOf(element)).getText();
    }
    
    protected void clearText(WebElement element) {
    	wait.until(ExpectedConditions.visibilityOf(element)).clear();
    }
    
    protected void clearField(WebElement element) {
        wait.until(ExpectedConditions.visibilityOf(element));
        element.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        element.sendKeys(Keys.BACK_SPACE);
    }
    
    protected boolean isReadOnly(WebElement element) {
    	try {
    		String readOnly = wait.until(ExpectedConditions.visibilityOf(element)).getAttribute("readonly");
    		return (readOnly != null);
    	}
		catch(Exception e) {
			return false;
		}
    }

}

