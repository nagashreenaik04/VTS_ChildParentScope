package pageObjects.admin;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.WebDriverWait;

import pageObjects.BasePage;

public class AdminEditDevicePage extends BasePage{
	
	public AdminEditDevicePage(WebDriver driver, WebDriverWait wait) {
		super(driver, wait);
	}
	
	@FindBy(xpath = "//h3[normalize-space(.)='Edit Device']")
	private WebElement editDeviceHeading;
	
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
	
	@FindBy(xpath = "//button[normalize-space(.)='Update']")
	private WebElement updateBtn;
	
	public boolean isEditDevicePageDisplayed() {
		return isElementVisible(editDeviceHeading);
	}
	
	public void editDeviceId(String deviceId) {
		clearAndType(txtDeviceId,deviceId);
	}
	
	public void editImei(String imei) {
		clearAndType(txtImei, imei);
	}
	
	public void editSimeNumber(String sim) {
		clearAndType(txtSimNumber, sim);
	}
	
	public void editFirmwareVersion(String firmwareVer) {
		clearAndType(txtFirmwareVersion, firmwareVer);
	}
	
	public boolean isDeviceTypeReadOnly() {
		return isReadOnly(txtDeviceType);
	}
	
	public void clickUpdateBtn() {
		clickElement(updateBtn);
	}
}

