package pageObjects.admin;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.WebDriverWait;

import pageObjects.BasePage;

public class AdminLoginPage extends BasePage{
	
	public AdminLoginPage(WebDriver driver, WebDriverWait wait){
		super(driver,wait);
	}
	
	@FindBy(xpath ="//input[@type='email']")
	WebElement txtEmail;
	
	
	@FindBy(xpath ="//input[@placeholder='Enter password']")
	WebElement txtPswd;
	
	@FindBy(xpath="//button[@type='submit']")
	WebElement btnLogin;
	
	@FindBy(xpath="//h1[normalize-space(.)='Super Admin Login']")
	WebElement lgnHeading;
	
	@FindBy(xpath = "(//p)[1]")
	WebElement errMessage;
	
	@FindBy(xpath = "//span[contains(@class,'cursor-pointer')]")
	WebElement eyeIcon;
	
	public void setEmail(String email)
	{
		enterText(txtEmail, email);
	}
	
	public void setPassword(String pswd)
	{
		enterText(txtPswd, pswd);
	}
	
	public void clickLogin()
	{
		clickElement(btnLogin);
	}
	
	public String getLoginHeading()
	{
		return getText(lgnHeading);
	}
	
	public String getErrMsg()
	{
		return getText(errMessage);
	}
	
	public String getPasswordAttributeType()
	{
		return getAttribute(txtPswd, "type");
	}

	public void clickEyeIcon() 
	{
		clickElement(eyeIcon);
	}
	
	public void login(String email, String pswd) 
	{
		enterText(txtEmail,email);
		enterText(txtPswd,pswd);
		clickElement(btnLogin);
	}
}
