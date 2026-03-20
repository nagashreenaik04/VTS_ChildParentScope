package pageObjects.admin;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.WebDriverWait;

import pageObjects.BasePage;

public class AdminProfilePage extends BasePage{
	
	public AdminProfilePage(WebDriver driver,WebDriverWait wait) {
		super(driver,wait);
	}
	
	@FindBy(xpath = "//span[normalize-space(.)='Profile']")
	WebElement lnkProfile;
	
	@FindBy(xpath = "//h2[normalize-space(.)='Profile']")
	WebElement pflHeading;
	
	@FindBy(xpath = "//button[normalize-space(.)='Change']")
	WebElement btnChange;
	
	@FindBy(xpath = "//input[@placeholder='Enter current password']")
	WebElement txtCurPswd;
	
	@FindBy(xpath = "//input[@placeholder='Enter new password']")
	WebElement txtNewPswd;
	
	@FindBy(xpath = "//input[@placeholder='Confirm new password']")
	WebElement txtCnfmPswd;
	
	@FindBy(xpath = "//button[normalize-space(.)='Update Password']")
	WebElement btnUpdtPswd;
	
	@FindBy(xpath = "(//button[normalize-space(.)='Cancel'])[1]")
	WebElement btnCancel1;
	
	@FindBy(xpath = "(//button[normalize-space(.)='Cancel'])[2]")
	WebElement btnCancel2;
	
	@FindBy(xpath = "//button[contains(@class,'absolute')]")
	WebElement editIcon;
	
	@FindBy(xpath = "(//label[contains(text(),'Full Name')]/following::input)[1]")
	WebElement txtFullName;
	
	@FindBy(xpath = "(//label[text()='Phone']/following::input)[1]")
	WebElement txtPhone;
	
	@FindBy(xpath = "(//label[contains(text(),'Email')]/following::input)[1]")
	WebElement txtEmail;
	
	@FindBy(xpath = "//button[text()='Save Changes']")
	WebElement btnSaveChanges;
	
	@FindBy(xpath = "//h2[contains(@class,'mt-4')]")
	WebElement fullName;
	
	@FindBy(xpath = "(//p[text()='Phone']/following::p)[1]")
	WebElement phone;
	
	@FindBy(xpath = "//h2[text()='Profile updated successfully']")
	WebElement pflSucMsg;
	
	@FindBy(xpath = "//h2[text()='Password changed successfully']")
	WebElement chngPswdSucMsg;
	
	@FindBy(id = "swal2-html-container")
	WebElement errMsg;
	
	@FindBy(xpath = "//button[normalize-space(.)='OK']")
	WebElement btnOk;	
	
	@FindBy(xpath = "(//p[text()='Updated At']/following::p)[1]")
	WebElement updtAt;
	
	@FindBy(xpath = "(//p[text()='Last Login']/following::p)[1]")
	WebElement lstLgn;
	
	@FindBy(xpath = "//button[text()='Show' or text()='Hide'] ")
	List<WebElement> showHideLinks;
	
	public void clickProfileLink() {
		clickElement(lnkProfile);
	}
	
	public void clickChangeBtn() {
		clickElement(btnChange);
	}
	
	public void enterOldPswd(String curPswd) {
		enterText(txtCurPswd,curPswd);
	}
	
	public void enterNewPswd(String newPswd) {
		enterText(txtNewPswd, newPswd);
	}
	
	public void enterCnfmPswd(String cnfmPswd) {
		enterText(txtCnfmPswd,cnfmPswd);
	}
	
	public void clickUpdtPswdBtn() {
		clickElement(btnUpdtPswd);
	}
	
	public void clickCancel1Btn() {
		clickElement(btnCancel1);
	}
	
	public void clickCancel2Btn() {
		clickElement(btnCancel2);
	}
	
	public String getProfileHeading() {
		return getText(pflHeading);
	}
	
	public void clickEditIcon() {
		clickElement(editIcon);
	}
	
	public void clearAndEnterFullName(String fullName) {
		clearAndType(txtFullName,fullName);
	}

	public void clearAndEnterPhoneNum(String phone) {
		clearAndType(txtPhone,phone);
	}
	
	public void clickSaveChanges() {
		clickElement(btnSaveChanges);
	}
	
	public String getFullNameValue() {
		String fN = fullName.getText();
		return fN;
	}
	
	public String getPhoneValue() {
		return getText(phone);
	}
	
	public String getProfileSuccessMessage() {
		return getText(pflSucMsg);
	}
	
	public String getErrorMsg() {
		return getText(errMsg);
	}
	
	public void clickOkBtn() {
		clickElement(btnOk);
	}
	
	public String getPhoneVal() {
		return getAttribute(txtPhone, "value");
	}
	
	public String getSaveChangeBtnStatus() {
		boolean btnSts = isEnabled(btnSaveChanges);
		if(btnSts==false) {
			return "Disabled";
		}
		else {
			return "Enabled";
		}
	}
	
	public String getChangePasswordSucMsg() {
		return getText(chngPswdSucMsg);
	}
	
	public String getUpdPswdBtnStatus() {
		boolean btnSts = isEnabled(btnUpdtPswd);
		if(btnSts == false) {
			return "Disabled";
		}
		else {
			return "Enabled";
		}
	}
	
	public String getUpdatedAt() {
		return getText(updtAt);
	}
	
	public String getLastLogin() {
		return getText(lstLgn);
	}
	
	public boolean checkEmailField() {
		return isEnabled(txtEmail);
	}
	
	public String getFullNameVal() {
		return getAttribute(txtFullName,"value");
	}
	
	public String getOldPswdVal() {
		return getAttribute(txtCurPswd,"value");
	}
	
	public String getNewPswdVal() {
		return getAttribute(txtNewPswd,"value");
	}
	
	public String getCnfmPswdVal() {
		return getAttribute(txtCnfmPswd,"value");
	}
	
	public String getPasswordFieldType(String fieldName) {
	    switch(fieldName.toLowerCase()) {
	        case "oldpassword":  return getAttribute(txtCurPswd,"type");
	        case "newpassword":  return getAttribute(txtNewPswd,"type");
	        case "cnfmpassword": return getAttribute(txtCnfmPswd,"type");
	        default: throw new IllegalArgumentException(
	                     "Invalid field name: " + fieldName);
	    }
	}
	
	public void clickShowHideToggle(String fieldName) {
		switch(fieldName.toLowerCase()) {
		case "oldpassword": clickElement(showHideLinks.get(0)); break;
		case "newpassword": clickElement(showHideLinks.get(1)); break;
		case "cnfmpassword": clickElement(showHideLinks.get(2)); break;
		default: throw new IllegalArgumentException(
				"Invalid field name: " + fieldName);
		}
	}
	
	
}


