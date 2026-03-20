package testCases.admin;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import pageObjects.admin.AdminCreateRolePage;
import pageObjects.admin.AdminEditRolePage;
import pageObjects.admin.AdminGenericPage;
import pageObjects.admin.AdminLoginPage;
import pageObjects.admin.AdminRolesPage;
import testBase.BaseClass;
import utilities.ExcelUtils;

public class AdminRolesTest extends BaseClass{

	public AdminLoginPage loginPage;
	public AdminGenericPage genericPage;
	public AdminRolesPage rolesPage;
	public AdminCreateRolePage crtRolePage;
	public AdminEditRolePage edtRolePage;
	
	public String rlsHeading = "Manage Roles";
	public String crtRlHeading = "Create Role";
	
	public String crtRlSucMsg = "Role created!";
	public String updtRlSucMsg = "Role updated!";
	
	private static final String EXCEL_PATH = ".\\testdata\\adminRolesTD.xlsx";
	
	public String rlName = "";
	public String desc = "";
	
	@BeforeClass
	public void initPages() {
		openPortal("superadmin");
		loginPage = new AdminLoginPage(driver,wait);
		genericPage = new AdminGenericPage(driver,wait);
		rolesPage = new AdminRolesPage(driver, wait);
		crtRolePage = new AdminCreateRolePage(driver,wait);
		edtRolePage = new AdminEditRolePage(driver, wait);
		
		//login once before all tests
		loginPage.login(p.getProperty("adminEmail"), p.getProperty("adminPassword"));
	}
	
	// TC_011 & TC_012 -P1
//	@Test
	public void verifyRoleCreatedSuccessfullyAndDisplaySuccessMessage() throws InterruptedException {
		//Navigate to Manage Roles page
		rolesPage.clickRolesLink();
		Assert.assertEquals(rolesPage.getRolesHead(),rlsHeading,
				"Manage Roles page not displayed");
		
		// Click Add Role
		rolesPage.clickAddRoleBtn();
		Assert.assertEquals(crtRolePage.getCreateRolePageHeading(), crtRlHeading,
				"Create Role page not displayed after clicking Add Role button");
		
		// TC_011 — Fill in all role details and submit
		crtRolePage.enterRoleName(rlName);
		crtRolePage.enterDescri(desc);
		crtRolePage.selectAllPermissions();
		crtRolePage.clickCreateRoleBtn();
		
		// TC_012 — Verify success message
        String successMsg = rolesPage.getRoleCreatedSucMsg();
        Assert.assertEquals(successMsg, crtRlSucMsg,
                "Success message mismatch after role creation. Got: " + successMsg);
		
	}
	
	// TC_013 - P1
//	@Test(dependsOnMethods = "verifyRoleCreatedSuccessfullyAndDisplaySuccessMessage")
	public void verifyCreatedRoleDisplayedInManageRolesTable() {
		rolesPage.clickRolesLink();
		Assert.assertEquals(rlsHeading, rolesPage.getRolesHead(),
				"Manage Roles page not displayed");
		
		//validate 
		boolean isRoleVisible = rolesPage.isRoleDisplayedInTable("Tester");
        Assert.assertTrue(isRoleVisible,
                "Newly created role [" + "Tester"
                + "] is NOT displayed in Manage Roles table");
	}
	
	// TC_019 & TC_020 - P1
//	@Test
	public void verifyRoleUpdatedSuccessfullyAndDisplaySuccessMessage() throws InterruptedException {
		//Navigate to Manage Roles page
		rolesPage.clickRolesLink();
		Assert.assertEquals(rolesPage.getRolesHead(),rlsHeading,
				"Manage Roles page not displayed");
				
		// Click Add Role
//		rolesPage.clickAddRoleBtn();
//		
//		//Fill the details
//		crtRolePage.enterRoleName("");
//		crtRolePage.enterDescri("");
//		crtRolePage.selectAllPermissions();
//		crtRolePage.clickCreateRoleBtn();
		
		//click on edit icon
		rolesPage.clickEditIconForRole("Test");
		
		// TC_019 — Edit the role details
		edtRolePage.editRoleName("Tester");
		edtRolePage.editDescri("");
		edtRolePage.unSelectAllPermissions();
		edtRolePage.clickUpdateRoleBtn();
		
		// TC_020 — Verify success message
        String successMsg = rolesPage.getRoleUpdatedSucMsg();
        Assert.assertEquals(successMsg, updtRlSucMsg ,
                "Success message mismatch after role update. Got: " + successMsg);
		Thread.sleep(1000);
				
	}
	
	// TC_021 - P1
//	@Test(dependsOnMethods = "verifyRoleUpdatedSuccessfullyAndDisplaySuccessMessage")
	public void verifyUpdatedRoleInfoDisplayedInManageRolesTable() {
		rolesPage.clickRolesLink();
		Assert.assertEquals(rlsHeading, rolesPage.getRolesHead(),
				"Manage Roles page not displayed");
		
		//validate 
		boolean isRoleVisible = rolesPage.isRoleDisplayedInTable("Tester");
        Assert.assertTrue(isRoleVisible,
                "Newly created role [" + "Tester"
                + "] is NOT displayed in Manage Roles table");
	}
	
	// TC_032 & TC_033 - P1
//	@Test
	public void verifyRoleStatusToggledAndUpdatedInManageRolesTable() {
		rolesPage.clickRolesLink();
		Assert.assertEquals(rlsHeading, rolesPage.getRolesHead(),
				"Manage Roles page not displayed");
		
		// Capture BEFORE status
        String statusBefore = rolesPage.getRoleStatusFromTable("Tester");
		
		//TC_032 — Toggle the status
		rolesPage.clickStatusToggleForRole("Tester");
		
		// Verify success message
        String sucMsg = rolesPage.getRoleStatusMsg();
        Assert.assertTrue(
        		sucMsg.contains("deactivated") || sucMsg.contains("activated"),
                "Status toggle success message not displayed. Got: " + sucMsg);
        
        // TC_033 — Verify status changed in table
        rolesPage.getRoleStatusFromTable("Tester");
        String statusAfter = rolesPage.getRoleStatusFromTable("Tester");
        
        Assert.assertNotEquals(statusAfter, statusBefore,
                "Role status did NOT change after toggle."
                + " Before: " + statusBefore + " | After: " + statusAfter);

        // Verify correct transition
        if (statusBefore.equalsIgnoreCase("Active")) {
            Assert.assertTrue(statusAfter.equalsIgnoreCase("Inactive"),
                    "Expected Inactive after toggle but got: " + statusAfter);
        } else {
            Assert.assertTrue(statusAfter.equalsIgnoreCase("Active"),
                    "Expected Active after toggle but got: " + statusAfter);
        }     
	}
	
	@DataProvider(name = "validSearchData")
	public Object[][] getValidSearchData() throws IOException {
        return ExcelUtils.getTestData(EXCEL_PATH, "TC_RL_Valid_Search");
    }
	
	// TC_036 - P1
//	@Test(dataProvider = "validSearchData")
	public void verifySearchWithValidRoleNameDisplaysResult(String validRoleName, String expResult) throws InterruptedException {
		rolesPage.clickRolesLink();
		Assert.assertEquals(rlsHeading, rolesPage.getRolesHead(),
				"Manage Roles page not displayed");
		rolesPage.enterSearchText(validRoleName);
		
		boolean isFound = rolesPage.isRoleDisplayedInTable(validRoleName);
		Assert.assertTrue(isFound,
                "Valid role [" + validRoleName + "] not found in search results");	
		
		
	}
	
	@DataProvider(name = "inValidSearchData")
	public Object[][] getInValidSearchData() throws IOException {
        return ExcelUtils.getTestData(EXCEL_PATH, "TC_RL_Invalid_Search");
    }
	
	// TC_037 - P1
//	@Test(dataProvider = "inValidSearchData")
	public void verifySearchWithInvalidRoleNameDisplaysNoRolesFound(String invalidRoleName, String expMsg) {
		rolesPage.clickRolesLink();
		Assert.assertEquals(rlsHeading, rolesPage.getRolesHead(),
				"Manage Roles page not displayed");
		rolesPage.enterSearchText(invalidRoleName);
		
		String actualMessage = rolesPage.getNoRolesFoundMessage();
        Assert.assertEquals(actualMessage, expMsg,
                "No roles found message mismatch for search: ["
                + invalidRoleName + "]. Got: " + actualMessage);
		
	}
	
	// TC_007 - P2
//	@Test
	public void verifyErrorMessageWhenRoleNameFieldIsEmpty() {
		rolesPage.clickRolesLink();
		rolesPage.clickAddRoleBtn();
		
		// Click Create Role without entering Role Name
		crtRolePage.clickCreateRoleBtn();

        String errorMsg = crtRolePage.getRoleNameErrorMessage();
        Assert.assertEquals(errorMsg, "Role name is required",
                "Error message mismatch. Got: " + errorMsg);
	}
	
	// TC_029 - P2
//	@Test
	public void verifyErrorMessageWhenRoleNameClearedInEditRolePage() throws InterruptedException {
		rolesPage.clickRolesLink();
		
		//click on edit icon
		rolesPage.clickEditIconForRole("Tester");
		Assert.assertTrue(edtRolePage.isEditRolePageDisplayed(),
                "Edit Role page not displayed");
		
		//Clear Role Name and click Update
		edtRolePage.clearRoleNameField();
		edtRolePage.clickUpdateRoleBtn();
		
		//validate
		String errorMsg = edtRolePage.getRoleNameErrorMessage();
        Assert.assertEquals(errorMsg, "Role name is required",
                "Error message mismatch after clearing role name. Got: " + errorMsg);
	}
	
	// TC_028 - P2
//	@Test
	public void verifyUpdateRoleButtonDisabledWithoutAnyChanges() {
		rolesPage.clickRolesLink();
		
		//click on edit icon
		rolesPage.clickEditIconForRole("Tester");
		Assert.assertTrue(edtRolePage.isEditRolePageDisplayed(),
                "Edit Role page not displayed");
		
		//clear and eneter old data
		edtRolePage.editRoleName("Tester");
		
		// Do NOT make any changes
        boolean isEnabled = edtRolePage.isUpdateRoleButtonEnabled();
        Assert.assertFalse(isEnabled,
                "Update Role button should be DISABLED without changes but it is ENABLED");

        edtRolePage.clickCancelBtn();
		
	}
	
	// TC_010 - P2
//	@Test
	public void verifyRoleCreatedWithOnlyRoleNameWithoutDescriptionAndPermissions() {
		rolesPage.clickRolesLink();
		rolesPage.clickAddRoleBtn();
		Assert.assertEquals(crtRolePage.getCreateRolePageHeading(), crtRlHeading,
				"Create Role page not displayed after clicking Add Role button");
		
		// Enter Role Name only — no description, no permissions
		crtRolePage.enterRoleName("");
		crtRolePage.clickCreateRoleBtn();
        
		//verify created role only with role name not description and permission
        boolean isRoleVisible = rolesPage.isRoleDisplayedInTable("Tester");
        Assert.assertTrue(isRoleVisible,
                "Newly created role [" + "Tester"
                + "] is NOT displayed in Manage Roles table");
		
	}
	
	// TC_030 - P2
//	@Test
	public void verifyUpdateRoleButtonClickableWithoutDescription() {
		rolesPage.clickRolesLink();
		rolesPage.clickEditIconForRole("Tester");
		Assert.assertTrue(edtRolePage.isEditRolePageDisplayed(),
                "Edit Role page not displayed");
		
		// Clear description and update
		edtRolePage.clearDescriptionField();
		edtRolePage.clickUpdateRoleBtn();
		
		//verify the update success message
		String successMsg = rolesPage.getRoleUpdatedSucMsg();
        Assert.assertEquals(successMsg, updtRlSucMsg ,
                "Success message mismatch after role update. Got: " + successMsg);
		
	}
	
	// TC_022 - P2
//	@Test
	public void verifyLastUpdatedTimestampRefreshesAfterRoleUpdate() {
		rolesPage.clickRolesLink();
		
		// Capture Before Last Updated time stamp
		rolesPage.clickViewIconForRole("Tester");
		String lastUpdatedBefore = rolesPage.getUpdatedAt();
		rolesPage.clickCloseIcon();
		
		rolesPage.clickEditIconForRole("Tester");
		Assert.assertTrue(edtRolePage.isEditRolePageDisplayed(),
                "Edit Role page not displayed");
		
		//clear the description field
		edtRolePage.editDescri("kdieiiy");
		edtRolePage.clickUpdateRoleBtn();
		
		// Capture AFTER Last Updated time stamp
		rolesPage.clickViewIconForRole("Tester");
		String lastUpdatedAfter = rolesPage.getUpdatedAt();
		
		//Validate Update At date and Time
		Assert.assertNotEquals(lastUpdatedAfter, lastUpdatedBefore,
                "Last Updated timestamp did NOT change after role update."
                + " Before: " + lastUpdatedBefore + " | After: " + lastUpdatedAfter);
	
	}
	
	// TC_023 - P2
//	@Test
	public void verifyCreatedAtTimestampUnchangedAfterRoleUpdate() {
		rolesPage.clickRolesLink();
		
		// Capture Before Created at time stamp
		rolesPage.clickViewIconForRole("Tester");
		String createdAtBefore = rolesPage.getCreatedAt();
		rolesPage.clickCloseIcon();
		
		rolesPage.clickEditIconForRole("Tester");
		Assert.assertTrue(edtRolePage.isEditRolePageDisplayed(),
                "Edit Role page not displayed");
		
		//clear the description field
		edtRolePage.editDescri("kdieiy");
		edtRolePage.clickUpdateRoleBtn();
		
		// Capture AFTER Last Updated time stamp
		rolesPage.clickViewIconForRole("Tester");
		String createdAtAfter = rolesPage.getCreatedAt();
		
		//Validate Update At date and Time
		Assert.assertEquals(createdAtAfter, createdAtBefore,
                "Created At timestamp did change after role update."
                + " Before: " + createdAtBefore + " | After: " + createdAtAfter);
	}
	
	// TC_035 - P2
//	@Test
	public void verifyStatusInfoCorrectInRoleDetailsPopupAfterStatusChange() throws InterruptedException {
		rolesPage.clickRolesLink();
		
		// Capture status before toggle
		rolesPage.clickViewIconForRole("Tester");
		String statusInfoBefore = rolesPage.getCreatedAt();
		rolesPage.clickCloseIcon();
		
		// Toggle status
		rolesPage.clickStatusToggleForRole("Tester");
		
		Thread.sleep(1000);
		// Open View popup and check status
		rolesPage.clickViewIconForRole("Tester");
		String statusInfoAfter = rolesPage.getUpdatedAt();
				
		//Validate Update At date and Time
		Assert.assertNotEquals(statusInfoAfter, statusInfoBefore,
		          " Status not changed."
		           + " Before: " + statusInfoBefore + " | After: " + statusInfoAfter);
	}
	
	// TC_034 - P2
//	@Test
	public void verifyLastUpdatedTimestampRefreshesAfterStatusChange() throws InterruptedException {
		rolesPage.clickRolesLink();
		
		// Capture Before Last Updated time stamp
		rolesPage.clickViewIconForRole("Tester");
		String lastUpdatedBefore = rolesPage.getUpdatedAt();
		rolesPage.clickCloseIcon();
		
		// Toggle status
		rolesPage.clickStatusToggleForRole("Tester");
				
		Thread.sleep(1000);
		// Capture AFTER Last Updated time stamp
		rolesPage.clickViewIconForRole("Tester");
		String lastUpdatedAfter = rolesPage.getUpdatedAt();
				
		//Validate Update At date and Time
		Assert.assertNotEquals(lastUpdatedAfter, lastUpdatedBefore,
		            "Last Updated timestamp did NOT change after status update."
		             + " Before: " + lastUpdatedBefore + " | After: " + lastUpdatedAfter);
	}
	
	@DataProvider(name = "roleNameData")
    public Object[][] getRoleNameData() throws IOException {
        return ExcelUtils.getTestData(EXCEL_PATH, "TC_RL_Role_Name_Field");
    }
	
	@DataProvider(name = "descriptionData")
	public Object[][] getDescriptionData() throws IOException {
	    return ExcelUtils.getTestData(EXCEL_PATH, "TC_RL_Desc_Field");
	}
	
	// TC_006 - P3
//	@Test(dataProvider = "roleNameData")
	public void verifyRoleNameFieldAcceptsAlphabetsNumbersAndSpecialCharacters(String roleName, String expRoleName) {
		rolesPage.clickRolesLink();
		rolesPage.clickAddRoleBtn();
		Assert.assertEquals(crtRolePage.getCreateRolePageHeading(), crtRlHeading,
				"Create Role page not displayed after clicking Add Role button");
		
		//validate the Role name field
		crtRolePage.enterRoleName(roleName);
		
		String actRoleName = crtRolePage.getRoleNameVal();
		Assert.assertEquals(actRoleName, expRoleName,
				"Actual and Expected Role name values are different. Expected: "+ expRoleName + "Actual: " + actRoleName);		
	}
	
	// TC_008 - P3
//	@Test(dataProvider = "descriptionData")
	public void verifyDescriptionFieldAcceptsAlphabetsNumbersAndSpecialCharacters(String desc, String expDesc) {
		rolesPage.clickRolesLink();
		rolesPage.clickAddRoleBtn();
		Assert.assertEquals(crtRolePage.getCreateRolePageHeading(), crtRlHeading,
				"Create Role page not displayed after clicking Add Role button");
		
		//validate the Description field
		crtRolePage.enterDescri(desc);
		
		String actDesc = crtRolePage.getDescText();
		Assert.assertEquals(actDesc, expDesc,
				"Actual and Expected Description details are different. Expected: "+ expDesc + "Actual: " + actDesc);
	}
	
	// TC_025 - P3
//	@Test(dataProvider = "roleNameData")
	public void verifyRoleNameFieldAcceptsAllCharacterTypesInEditRolePage(String roleName, String expRoleName) {
		rolesPage.clickRolesLink();
		rolesPage.clickEditIconForRole("Tester");
		Assert.assertTrue(edtRolePage.isEditRolePageDisplayed(),
                "Edit Role page not displayed");
		
		//clear and validate the Role name field
		edtRolePage.editRoleName(roleName);
		
		String actRoleName = edtRolePage.getRoleNameVal();
		Assert.assertEquals(actRoleName, expRoleName,
				"Actual and Expected Role name values are different. Expected: "+ expRoleName + "Actual: " + actRoleName);		
	}
	
	// TC_027 - P3
//	@Test(dataProvider = "descriptionData")
	public void verifyDescriptionFieldAcceptsAllCharacterTypesInEditRolePage(String desc, String expDesc) {
		rolesPage.clickRolesLink();
		rolesPage.clickEditIconForRole("Tester");
		Assert.assertTrue(edtRolePage.isEditRolePageDisplayed(),
                "Edit Role page not displayed");
		
		//validate the Description field
		edtRolePage.editDescri(desc);
		
		String actDesc = edtRolePage.getDescText();
		Assert.assertEquals(actDesc, expDesc,
				"Actual and Expected Description details are different. Expected: "+ expDesc + "Actual: " + actDesc);
	}
	
	// TC_017 - P3
//	@Test
	public void verifyCreatedAtInfoIsProperAfterRoleCreation() {
		rolesPage.clickRolesLink();
		rolesPage.clickEditIconForRole("Tester");
		Assert.assertTrue(edtRolePage.isEditRolePageDisplayed(),
                "Edit Role page not displayed");
		
		//enter the details and create a role
		crtRolePage.enterRoleName(rlName);
		crtRolePage.enterDescri("");
		crtRolePage.selectAllPermissions();
		crtRolePage.clickCreateRoleBtn();
		
		//validate success message
		String successMsg = rolesPage.getRoleCreatedSucMsg();
	    Assert.assertEquals(successMsg, crtRlSucMsg,
	           "Success message mismatch after role creation. Got: " + successMsg);
	    
	    //navigate to the Role details popup
	    rolesPage.clickViewIconForRole(rlName);
	    
	    //validate the created At date
	    String createAt = rolesPage.getCreatedAt();
	    Assert.assertNotNull(createAt,
	    		"Created at is null");		
	}
	
	// TC_018 - P3
//	@Test
	public void verifyLastUpdatedIsEmptyAfterRoleCreation() {
		rolesPage.clickRolesLink();
		rolesPage.clickEditIconForRole("Tester");
		Assert.assertTrue(edtRolePage.isEditRolePageDisplayed(),
                "Edit Role page not displayed");
		
		//enter the details and create a role
		crtRolePage.enterRoleName(rlName);
		crtRolePage.enterDescri("");
		crtRolePage.selectAllPermissions();
		crtRolePage.clickCreateRoleBtn();
		
		//validate success message
		String successMsg = rolesPage.getRoleCreatedSucMsg();
	    Assert.assertEquals(successMsg, crtRlSucMsg,
	           "Success message mismatch after role creation. Got: " + successMsg);
	    
	    //navigate to the Role details popup
	    rolesPage.clickViewIconForRole(rlName);
	    
	    //validate the created At date
	    String lastUpdated = rolesPage.getUpdatedAt();
	    Assert.assertNull(lastUpdated,
	    		"Last Updated is not null");
	}
	
	// TC_031 - P3
//	@Test
	public void verifyHomeLinkNavigatesToDashboard() {
		rolesPage.clickRolesLink();
		Assert.assertEquals(rolesPage.getRolesHead(),rlsHeading,
				"Manage Roles page not displayed");
		
		//click on the Home link
		genericPage.clickHomeLink();
		
		//validate the dashboard page
		Assert.assertEquals(driver.getCurrentUrl(), p.getProperty("base.url")+"/",
		        "Navigation failed - dashboard not loaded");
	}
	
	@DataProvider(name = "duplicateRoleNameData")
	public Object[][] getDuplicateRoleNameData() throws IOException {
	    return ExcelUtils.getTestData(EXCEL_PATH, "TC_RL_Dupli_RN_Field");
	}
	
	// TC_038 - P1
	@Test 
	public void verifyErrorMessageWhenCreatingDuplicateRoleName() {
		rolesPage.clickRolesLink();
		rolesPage.clickAddRoleBtn();
		Assert.assertEquals(crtRolePage.getCreateRolePageHeading(), crtRlHeading,
				"Create Role page not displayed after clicking Add Role button");
		
		//enter the duplicate role name and click create role button
		crtRolePage.enterRoleName("Tester");
		crtRolePage.clickCreateRoleBtn();
		
		//validate the error message
		String errMsg = crtRolePage.getRoleNameErrorMessage();
		Assert.assertEquals(errMsg, "Role already exists",
				"Actual and expected error message are different. Error message got: "+ errMsg);
		
	}
	
	// TC_039 - P1
	@Test 
	public void verifyErrorMessageWhenEditingWithExistingRoleName() {
		rolesPage.clickRolesLink();
		rolesPage.clickEditIconForRole("Child");
		Assert.assertTrue(edtRolePage.isEditRolePageDisplayed(),
                "Edit Role page not displayed");
		
		//enter the duplicate role name and click the update role button
		edtRolePage.editRoleName("Tester");
		edtRolePage.clickUpdateRoleBtn();
		
		//validate the error message
		String errMsg = edtRolePage.getRoleNameErrorMessage();
		Assert.assertEquals(errMsg, "Role already exists",
				"Actual and expected error message are different. Error message got: "+ errMsg);
		
	}
	
	//Refresh the page 
	@AfterMethod
	public void eachMethodAfter() throws InterruptedException {
		driver.navigate().refresh();
		Thread.sleep(2000);
	}
	
	//Logout the super admin website
	@AfterClass()
	public void eachClassAfter() throws InterruptedException {
		genericPage.clickPrflDrpdwn();
		genericPage.clickSignoutBtn();
		Assert.assertTrue(driver.getCurrentUrl().contains("superadminlogin"));
        Thread.sleep(1000);
		
	}
	
}
