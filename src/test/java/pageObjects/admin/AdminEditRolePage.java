package pageObjects.admin;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.WebDriverWait;

import pageObjects.BasePage;

public class AdminEditRolePage extends BasePage{
	
	public AdminEditRolePage(WebDriver driver, WebDriverWait wait) {
		super(driver, wait);
	}

	@FindBy(xpath = "//h3[normalize-space(.)='Edit Role']")
	WebElement editRlHeading;
	
	@FindBy(xpath = "//label[contains(text(),'Role Name')]/following-sibling::input")
	private WebElement txtRoleName;
	
	@FindBy(xpath = "//label[text()='Description']/following-sibling::textarea")
	private WebElement txtDesc;
	
	@FindBy(xpath = "//button[text()='Cancel']")
	private WebElement btnCancel;
	
	@FindBy(xpath = "//button[normalize-space(.)='Update Role']")
	private WebElement btnUpdtRl;
	
	@FindBy(xpath = "//span[text()='Read:Vehicles']/preceding-sibling::input")
	private WebElement readVehiclesCb;
	
	@FindBy(xpath = "//span[text()='Write:Vehicles']/preceding-sibling::input")
	private WebElement writeVehiclesCb;
	
	@FindBy(xpath = "//span[text()='Read:Drivers']/preceding-sibling::input")
	private WebElement readDriversCb;
	
	@FindBy(xpath = "//span[text()='Write:Drivers']/preceding-sibling::input")
	private WebElement writeDriversCb;
	
	@FindBy(id = "swal2-html-container")
	private WebElement roleNameError;
	
	public boolean isEditRolePageDisplayed() {
		return isElementVisible(editRlHeading);
	}
	
	public void editRoleName(String rlName) {
		clearAndType(txtRoleName,rlName);
	}
	
	public void editDescri(String desc) {
		clearAndType(txtDesc,desc);
	}
	
	public void unSelectAllPermissions() {
	    unSelectIfChecked(readVehiclesCb);
	    unSelectIfChecked(writeVehiclesCb);
	    unSelectIfChecked(readDriversCb);
	    unSelectIfChecked(writeDriversCb);
	}
	
	private void unSelectIfChecked(WebElement checkbox) {
	    if (checkbox.isSelected()) {
	        checkbox.click();
	    }
	}
	
	public void clickUpdateRoleBtn() {
		clickElement(btnUpdtRl);
	}
	
	public void clickCancelBtn() {
		clickElement(btnCancel);
	}
	
	public void clearRoleNameField() {
		clearField(txtRoleName);
	}
	
	public String getRoleNameErrorMessage() {
		return getText(roleNameError);
	}
	
	public boolean isUpdateRoleButtonEnabled() {
		return isEnabled(btnUpdtRl);
	}
	
	public void clearDescriptionField() {
		clearField(txtDesc);
	}
	
	public String getRoleNameVal() {
		return getAttribute(txtRoleName, "value");
	}
	
	public String getDescText() {
		return getText(txtDesc);
	}
	
}
