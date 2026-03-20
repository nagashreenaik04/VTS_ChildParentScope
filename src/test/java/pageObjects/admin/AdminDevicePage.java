package pageObjects.admin;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import pageObjects.BasePage;

public class AdminDevicePage extends BasePage{
	
	public AdminDevicePage(WebDriver driver, WebDriverWait wait) {
		super(driver, wait);
	}
	
	@FindBy(xpath = "//span[text()='Manage Device']")
	private WebElement deviceLink;
	
	@FindBy(xpath = "//button[contains(text(),'Add Device')]")
	private WebElement addDeviceBtn;
	
	@FindBy(xpath = "//div[@class='relative']//child::select")
	private WebElement selectDevicesDrpDwn;
	
	@FindBy(tagName = "input")
	private WebElement searchField;
	
	@FindBy(xpath = "//h2[normalize-space(.)='Device created successfully!']")
	private WebElement deviceCreatedSuccessMessage;
	
	@FindBy(xpath = "//h2[normalize-space(.)='Device updated successfully!']")
	private WebElement deviceUpdatedSuccessMessage;
	
	@FindBy(xpath = "//h2[normalize-space(.)='Device deactivated successfully!']")
	private WebElement deviceStatusSuccessMessage;
	
	@FindBy(xpath = "//td[normalize-space(.)='No devices found']")
	private WebElement invalidSearchErrMsg;
	
	public void clickDeviceLink() {
		clickElement(deviceLink);
	}
	
	public void clickAddDeviceBtn() {
		clickElement(addDeviceBtn);
	}
	
	public void selectDeviceType(String deviceType) {
		Select select = selectElement(selectDevicesDrpDwn);
		select.selectByVisibleText(deviceType);
	}
	
	public void enterSerchText(String searchData) {
		enterText(searchField,searchData);
	}
	
	public String getDeviceCreatedSucMsg() {
		return getText(deviceCreatedSuccessMessage);
	}
	
	public String getDeviceUpdatedSucMsg() {
		return getText(deviceUpdatedSuccessMessage);
	}
	
	public String getDeviceStatusMsg() {
		return getText(deviceStatusSuccessMessage);
	}
	
	public boolean isDeviceDisplayedInTable(String deviceID) {
		By deviceRow = By.xpath("//table//td[text()='" + deviceID + "']");
		return isElementVisiable(deviceRow);
	}

	public void clickEditIconForDevice(String deviceID) {
	    String xpathPart1 = "//table//td[text()='";
	    String xpathPart2 = "']/following::button[contains(@class,'p-1.5 rounded-md text-gray')])[1]";
	    String fullXpath  = xpathPart1 + deviceID + xpathPart2;

	    By editIcon = By.xpath(fullXpath);
	    clickLocator(editIcon);
	}
	
	public void clickStatusToggleForDevice(String deviceID) {
		String xpathPart1 = "//table//td[text()='";
	    String xpathPart2 = "']/following::button[contains(@class,'p-1.5 rounded-md')])[1]";
	    String fullXpath  = xpathPart1 + deviceID + xpathPart2;
	    
	    By toggleStutusIcon = By.xpath(fullXpath);
	    clickLocator(toggleStutusIcon);
	}
	
	public void clickViewIconForRole(String deviceID) {
		String xpathPart1 = "//table//td[text()='";
	    String xpathPart2 = "']/following::button[contains(@class,'p-1.5 rounded-md text-blue')])[1]";
	    String fullXpath  = xpathPart1 + deviceID + xpathPart2;
	    
	    By viewIcon = By.xpath(fullXpath);
	    clickLocator(viewIcon);
	}
	
	public String getNoDevicesFoundMessage() {
		return getText(invalidSearchErrMsg);
	}
	
	public String getDeviceStatusFromTable(String deviceID) {
		String xpathPart1 = "//table//td[text()='";
	    String xpathPart2 = "']/following::span[contains(@class,'inline-flex')])[1]";
	    String fullXpath  = xpathPart1 + deviceID + xpathPart2;
	    
		By rlStatus = By.xpath(fullXpath);
		return getTextByLocator(rlStatus);
	}
	
	
	
	
}
