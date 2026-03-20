package pageObjects.admin;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import pageObjects.BasePage;

public class AdminRolesPage extends BasePage{
	
	public AdminRolesPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }
	
	@FindBy(xpath = "//span[text()='Manage Roles']")
	private WebElement rolesLink;
	
	@FindBy(xpath = "(//h2[text()='Manage Roles'])[1]")
	private WebElement rolesHead;
	
	@FindBy(xpath = "//button[text()='+ Add Role']")
	private WebElement addRoleBtn;
	
	@FindBy(xpath = "//input[contains(@placeholder,'Search roles')]")
	private WebElement searchBox;
	
	@FindBy(xpath = "//h2[text()='Role deactivated!' or text()='Role activated!']")
	private WebElement roleStatusSuccessMessage;
	
	@FindBy(xpath = "//h2[text()='Role created!']")
	private WebElement roleCreatedSuccessMessage;
	
	@FindBy(xpath = "//h2[text()='Role updated!']")
	private WebElement roleUpdatedSuccessMessage;
	
	@FindBy(xpath = "//td[normalize-space(.)='No roles found']")
	private WebElement invalidSearchErrMsg;
	
	@FindBy(xpath = "//b[text()='Created At:']/parent::div")
	private WebElement createdAt;
	
	@FindBy(xpath = "//b[text()='Last Updated:']/parent::div")
	private WebElement updatedAt;
	
	@FindBy(xpath = "//button[text()='×']")
	private WebElement closeIcon;
	
	@FindBy(xpath = "(//b[text()='Status:']/following::span)[1]")
	private WebElement statusInfo;
	
	
	public void clickRolesLink() {
		clickElement(rolesLink);
	}
	
	public String getRolesHead() {
		return getText(rolesHead);
	}
	
	public void clickAddRoleBtn() {
		clickElement(addRoleBtn);
	}
	
	public void enterSearchText(String srchVal) {
		enterText(searchBox,srchVal);
	}
	
	public String getRoleStatusMsg() {
		return getText(roleStatusSuccessMessage);
	}
	
	public String getRoleCreatedSucMsg() {
		return getText(roleCreatedSuccessMessage);
	}
	
	public boolean isRoleDisplayedInTable(String roleName) {
		By roleRow = By.xpath("//table//td//p[text()='" + roleName + "']");
		return isElementVisiable(roleRow);
	}
	
	public void clickEditIconForRole(String roleName) {
	    String xpathPart1 = "//table//tr//p[text()='";
	    String xpathPart2 = "']/following::button[@title='Edit Role']";
	    String fullXpath  = xpathPart1 + roleName + xpathPart2;

	    By editIcon = By.xpath(fullXpath);
	    clickLocator(editIcon);
	}
	
	public String getRoleUpdatedSucMsg() {
		return getText(roleUpdatedSuccessMessage);
	}
	
	public void clickStatusToggleForRole(String roleName) {
		String xpathPart1 = "//table//tr//p[text()='";
	    String xpathPart2 = "']/following::button[@title='Toggle Status']";
	    String fullXpath  = xpathPart1 + roleName + xpathPart2;
	    
	    By toggleStutusIcon = By.xpath(fullXpath);
	    clickLocator(toggleStutusIcon);
	}
	
	public String getRoleStatusFromTable(String roleName) {
		By rlStatus = By.xpath("//table//tr//p[text()='"+roleName+"']/following::span[contains(@class,'text-xs font-medium')]");
		return getTextByLocator(rlStatus);
	}
	
	public String getNoRolesFoundMessage() {
		return getText(invalidSearchErrMsg);
	}
	
	public void clickViewIconForRole(String roleName) {
		By viewIcon = By.xpath("//table//tr//p[text()='"+roleName + "']/following::button[@title='View Role']");
		clickLocator(viewIcon);
	}
	
	public String getCreatedAt() {
		return getText(createdAt);
	}
	
	public String getUpdatedAt() {
		return getText(updatedAt);
	}
	
	public void clickCloseIcon() {
		clickElement(closeIcon);
	}
	
	public String getStatusInfo() {
		return getText(statusInfo);
	}

}
