package pageObjects.admin;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.WebDriverWait;

import pageObjects.BasePage;

public class AdminCreateDevicePage extends BasePage{

	public AdminCreateDevicePage(WebDriver driver, WebDriverWait wait) {
		super(driver, wait);
	}
	
	@FindBy(xpath = "//h3[normalize-space(.)='Create Device']")
	private WebElement createDeviceHeading;
	
	@FindBy(xpath = "//label[contains(text(),'device id')]/following-sibling::input")
	private WebElement txtDeviceId;
	
	@FindBy(xpath = "//label[contains(text(),'imei')]/following-sibling::input")
	private WebElement txtImei;
	
	@FindBy(xpath = "//label[contains(text(),'device type')]/following-sibling::input")
	private WebElement txtDeviceType;
	
	@FindBy(xpath = "//label[contains(text(),'sim')]/following-sibling::input")
	private WebElement txtSimNumber;
	
	@FindBy(xpath = "//label[contains(text(),'firmware')]/following-sibling::input")
	private WebElement txtFirmwareVersion;
	
	@FindBy(xpath = "//button[normalize-space(.)='Create']")
	private WebElement createBtn;
	
	public boolean isCreateDevicePageDisplayed() {
		return isElementVisible(createDeviceHeading);
	}
	
	public void enterDeviceId(String deviceId) {
		enterText(txtDeviceId, deviceId);
	}
	
	public void enterImei(String imei) {
		enterText(txtImei,imei);
	}
	
	public void enterSimNumber(String sim) {
		enterText(txtSimNumber, sim);
	}
	
	public void enterFirmwareVersion(String firmwareVer) {
		enterText(txtFirmwareVersion, firmwareVer);
	}
	
	public boolean isDeviceTypeReadOnly() {
		return isReadOnly(txtDeviceType);
	}
	
	public void clickCreateBtn() {
		clickElement(createBtn);
	}
	
	
}
