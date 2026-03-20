package pageObjects.admin;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.WebDriverWait;

import pageObjects.BasePage;

public class AdminCreateRolePage extends BasePage{
	
	public AdminCreateRolePage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }
	
	@FindBy(xpath = "//h3[text()='Create Role']")
	private WebElement crtRlHead;

	@FindBy(xpath = "//label[contains(text(),'Role Name')]/following-sibling::input")
	private WebElement txtRoleName;
	
	@FindBy(xpath = "//label[text()='Description']/following-sibling::textarea")
	private WebElement txtDesc;
	
	@FindBy(xpath = "//button[text()='Cancel']")
	private WebElement btnCancel;
	
	@FindBy(xpath = "//button[text()='Create Role']")
	private WebElement btnCreateRl;
	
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
	
	public String getCreateRolePageHeading() {
		return getText(crtRlHead);
	}
	
	public void enterRoleName(String rlName) {
		enterText(txtRoleName,rlName);
	}
	
	public void enterDescri(String desc) {
		enterText(txtDesc,desc);
	}
	
	public void selectAllPermissions() {
	    selectIfNotChecked(readVehiclesCb);
	    selectIfNotChecked(writeVehiclesCb);
	    selectIfNotChecked(readDriversCb);
	    selectIfNotChecked(writeDriversCb);
	}
	
	private void selectIfNotChecked(WebElement checkbox) {
	    if (!checkbox.isSelected()) {
	        checkbox.click();
	    }
	}
	
	public void clickCreateRoleBtn() {
		clickElement(btnCreateRl);
	}
	
	public void clickCancelBtn() {
		clickElement(btnCancel);
	}
	
	public String getRoleNameErrorMessage() {
		return getText(roleNameError);
	}
	
	public String getRoleNameVal() {
		return getAttribute(txtRoleName, "value");
	}
	
	public String getDescText() {
		return getText(txtDesc);
	}
}
