package pageObjects.admin;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import pageObjects.BasePage;

public class AdminUsersPage extends BasePage{
	
	public AdminUsersPage(WebDriver driver,WebDriverWait wait) {
		super(driver,wait);
	}
	
	@FindBy(xpath = "//span[normalize-space(.)='View User']")
	WebElement viewUserLink;
	
	@FindBy(xpath = "//div[@class='relative']/following::select")
	WebElement drpdwnRole;
	
	@FindBy(xpath = "(//td//p)[1]")
	WebElement adminUser;
	
	@FindBy(xpath = "//td[contains(@class,'px-4 py-3 text')]")
	WebElement adminPhone;
	
	public void clickViewUserLink() {
		clickElement(viewUserLink);
	}
	
	public void selectRole(String role) {
		Select select = selectElement(drpdwnRole);
		select.selectByVisibleText(role);
	}
	
	public String getAdminUserName() {
		return getText(adminUser);
	}
	
	public String getAdminPhone() {
		return getText(adminPhone);
	}
	
}
