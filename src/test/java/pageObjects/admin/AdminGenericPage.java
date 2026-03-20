package pageObjects.admin;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.WebDriverWait;

import pageObjects.BasePage;

public class AdminGenericPage extends BasePage{
	
	public AdminGenericPage(WebDriver driver,WebDriverWait wait){
		super(driver,wait);
	}
	
	@FindBy(xpath = "//span[contains(@class,'mr-3 flex items-center justify-center rounded-full h-9 w-9 ')]")
	WebElement drpdwnPrfl;
	
	@FindBy(xpath = "//button[normalize-space(.)='Sign out']")
	WebElement btnSignOut;
	
	@FindBy(linkText = "Home")
	WebElement hmLink;	
	
	
	public void clickPrflDrpdwn() {
		clickElement(drpdwnPrfl);
	}
	
	public void clickSignoutBtn() {
		clickElement(btnSignOut);
	}
	
	public void clickHomeLink() {
		clickElement(hmLink);
	}
	

}
