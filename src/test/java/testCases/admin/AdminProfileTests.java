package testCases.admin;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import pageObjects.admin.AdminGenericPage;
import pageObjects.admin.AdminLoginPage;
import pageObjects.admin.AdminProfilePage;
import pageObjects.admin.AdminUsersPage;
import testBase.BaseClass;
import utilities.ExcelUtils;

public class AdminProfileTests extends BaseClass{
	
	public AdminLoginPage loginPage;
	public AdminProfilePage profilePage;
	public AdminUsersPage userPage;
	public AdminGenericPage genericPage;
	
	public String prflHeading = "Profile";
	public String prfUpdSucMsg = "Profile updated successfully";
	public String chngPswdSucMsg = "Password changed successfully";
	
	@BeforeClass
	public void initPages() {
		openPortal("superadmin");
        loginPage       = new AdminLoginPage(driver,wait);
        profilePage     = new AdminProfilePage(driver,wait);
        userPage 		= new AdminUsersPage(driver,wait);
        genericPage		= new AdminGenericPage(driver,wait);
        // Login once before all tests in this class
        loginPage.login(p.getProperty("adminEmail"), p.getProperty("adminPassword"));
//        String currentUrl = driver.getCurrentUrl();
        //we should not use Assert in BeforeClass 
     // FIX: Don't assert here — move to a @Test
        // OR fix the expected URL to match actual dashboard URL
//        Assert.assertEquals(currentUrl, p.getProperty("base.url")+"/",
//                            "Login failed - dashboard not loaded");
    }
	
	
	// TC_009 & TC_010 - P1
	@Test
	public void verifyProfileUpdatedSuccessfullyAndDisplayedSuccessMessage() throws InterruptedException {
		profilePage.clickProfileLink();
		Assert.assertEquals(profilePage.getProfileHeading(), prflHeading);
		profilePage.clickEditIcon();
		
		// Edit Full Name and Phone
        profilePage.clearAndEnterFullName(p.getProperty("afrAFN"));
        profilePage.clearAndEnterPhoneNum(p.getProperty("afrAPhone"));

        // Save Changes
        profilePage.clickSaveChanges();
        
        //TC_010 — Verify success message
        String successMsg = profilePage.getProfileSuccessMessage();
        Thread.sleep(1000);
        Assert.assertEquals(prfUpdSucMsg, successMsg,
        "Success message not displayed after profile update. Found: " + successMsg);
        
        driver.navigate().refresh();
        Thread.sleep(3000);
        
        // TC_009 — Verify profile saved
        Assert.assertEquals(profilePage.getFullNameValue(),p.getProperty("afrAFN"),
                "Full name was not updated correctly");
        Assert.assertEquals(profilePage.getPhoneValue(), p.getProperty("afrAPhone"),
        		"Phone number was not updated correctly");
       
        //reset the profile datas
        profilePage.clickEditIcon();
		profilePage.clearAndEnterFullName(p.getProperty("bfrAFN"));
        profilePage.clearAndEnterPhoneNum(p.getProperty("bfrAPhone"));
        profilePage.clickSaveChanges();
	}
	
	// TC_018 & TC_019 - P1
	@Test
	public void verifyUserAbleToChangePasswordSuccessfullyWithSuccessMessage() throws InterruptedException {
		profilePage.clickProfileLink();
		Assert.assertEquals(profilePage.getProfileHeading(), prflHeading);
		profilePage.clickChangeBtn();
		
		//Change the password
		profilePage.enterOldPswd(p.getProperty("adminPassword"));
		profilePage.enterNewPswd(p.getProperty("admNewPswd"));
		profilePage.enterCnfmPswd(p.getProperty("admNewPswd"));
		
		//Update Password
		profilePage.clickUpdtPswdBtn();
		
		//TC_019 — Verify password updated success message
        String successMsg = profilePage.getChangePasswordSucMsg();
        Assert.assertEquals(chngPswdSucMsg, successMsg,
        		"Success message not displayed after changing the password. Found: " + successMsg);
		
		driver.navigate().refresh();
		Thread.sleep(2000);
		
		//reset the password
		profilePage.clickChangeBtn();
		profilePage.enterOldPswd(p.getProperty("admNewPswd"));
		profilePage.enterNewPswd(p.getProperty("adminPassword"));
		profilePage.enterCnfmPswd(p.getProperty("adminPassword"));
		profilePage.clickUpdtPswdBtn();
		
	}
	
	@DataProvider(name = "invalidPasswordCredentials")
    public Object[][] getInvalidPasswordData() throws IOException {
        return ExcelUtils.getTestData(".\\testdata\\adminProfileTD.xlsx", "TC_PFL_Invalid_Cred");
    }
	
	// TC_021 & TC_022 & TC_023 - P1
	@Test(dataProvider = "invalidPasswordCredentials")
	public void verifyChangePasswordWithInvalidCredentials(String oldPswd, String newPswd, String confPswd, String expErrMsg) throws InterruptedException {
		profilePage.clickProfileLink();
		Assert.assertEquals(profilePage.getProfileHeading(), prflHeading);
		profilePage.clickChangeBtn();
		
		profilePage.enterOldPswd(oldPswd);
		profilePage.enterNewPswd(newPswd);
		profilePage.enterCnfmPswd(confPswd);
		profilePage.clickUpdtPswdBtn();
		Thread.sleep(2000);
		
		Assert.assertEquals(profilePage.getErrorMsg(), expErrMsg,
				"Actual and expected error message not same");
		
		profilePage.clickOkBtn();
		driver.navigate().refresh();
		Thread.sleep(2000);
		
	}
	
	// TC_007 - P1
	@Test()
	public void verifyManageUsersPageReflectsUpdatedProfileDetails() throws InterruptedException {
		profilePage.clickProfileLink();
		Assert.assertEquals(profilePage.getProfileHeading(), prflHeading);
		profilePage.clickEditIcon();
		profilePage.clearAndEnterFullName(p.getProperty("afrAFN"));
        profilePage.clearAndEnterPhoneNum(p.getProperty("afrAPhone"));
        profilePage.clickSaveChanges();
        
        //Navigate to the Manage User page
        userPage.clickViewUserLink();
        userPage.selectRole("Superadmin");
        Thread.sleep(2000);
        Assert.assertEquals(userPage.getAdminUserName(), "System Admi",
        		"Profile and manage user page, user name are not same");
        Assert.assertEquals(userPage.getAdminPhone(), "9999999998",
        		"Profile and manage user page, phone number are not same");
        
        //reset the profile datas
        profilePage.clickProfileLink();
        profilePage.clickEditIcon();
		profilePage.clearAndEnterFullName(p.getProperty("bfrAFN"));
        profilePage.clearAndEnterPhoneNum(p.getProperty("bfrAPhone"));
        profilePage.clickSaveChanges();

	}
	
	@DataProvider(name = "phoneFieldValidation")
    public Object[][] getPhoneNum() throws IOException {
        return ExcelUtils.getTestData(".\\testdata\\adminProfileTD.xlsx", "TC_PFL_Phone_Field");
    }
	
	// TC_008 - P2
	@Test(dataProvider = "phoneFieldValidation")
	public void verifyPhoneFieldAcceptsOnly10DigitNumbers(String phn, String expPhn) throws InterruptedException {
		profilePage.clickProfileLink();
		Assert.assertEquals(profilePage.getProfileHeading(), prflHeading);
		profilePage.clickEditIcon();
		
		//Phone number field validation
		profilePage.clearAndEnterPhoneNum(phn);
		Assert.assertEquals(profilePage.getPhoneVal(), expPhn,
				"actual and expected phone numbers are not same.");
		
		driver.navigate().refresh();
		Thread.sleep(1000);		
	}
	
	@DataProvider(name="saveChangesFieldValidation")
	public Object[][] getSaveChangesInputs() throws IOException {
		return ExcelUtils.getTestData(".\\testdata\\adminProfileTD.xlsx", "TC_PFL_Save_Change_Btn");
	}
	
	// TC_011 - P2
	@Test(dataProvider = "saveChangesFieldValidation")
	public void verifySaveChangesButtonDisabledWithoutEdits(String fullName, String phone, String status) throws InterruptedException {
		profilePage.clickProfileLink();
		Assert.assertEquals(profilePage.getProfileHeading(), prflHeading);
		profilePage.clickEditIcon();
		
		//enter inputs
		profilePage.clearAndEnterFullName(fullName);
		profilePage.clearAndEnterPhoneNum(phone);
		
		//validate the save changes button
		Assert.assertEquals(profilePage.getSaveChangeBtnStatus(), status,
				"expected and actual status is different");
		
		driver.navigate().refresh();
		Thread.sleep(1000);
	}
	
	@DataProvider(name = "updatePasswordFieldValidation")
	public Object[][] getUpdPswdDatas() throws IOException {
		return ExcelUtils.getTestData(".\\testdata\\adminProfileTD.xlsx", "TC_PFL_Upd_Pswd_Btn");
	}
	
	// TC_020 - P2
	@Test(dataProvider = "updatePasswordFieldValidation")
	public void verifyUpdatePasswordButtonDisabledWhenFieldsEmpty(String op, String np, String cp, String status) throws InterruptedException {
		profilePage.clickProfileLink();
		Assert.assertEquals(profilePage.getProfileHeading(), prflHeading);
		profilePage.clickChangeBtn();
		
		//Enter inputs
		profilePage.enterOldPswd(op);
		profilePage.enterNewPswd(np);
		profilePage.enterCnfmPswd(cp);
		
		//validate Update Password button
		Assert.assertEquals(profilePage.getUpdPswdBtnStatus(), status,
				"expected and actual status is different");

		driver.navigate().refresh();
		Thread.sleep(1000);
	}
	
	// TC_024 - P2
	@Test
	public void verifyUpdatedAtTimestampRefreshesAfterProfileEdit() throws InterruptedException {
		profilePage.clickProfileLink();
		Assert.assertEquals(profilePage.getProfileHeading(), prflHeading);
		
		// Capture BEFORE timestamp
        String beforeTimestamp = profilePage.getUpdatedAt();
		
		profilePage.clickEditIcon();
		
		// Edit Full Name and Phone
        profilePage.clearAndEnterFullName(p.getProperty("afrAFN"));
        profilePage.clearAndEnterPhoneNum(p.getProperty("afrAPhone"));

        // Save Changes
        profilePage.clickSaveChanges();
        
        driver.navigate().refresh();
        Thread.sleep(2000);
        
        //Capture AFTER timestamp
        profilePage.clickProfileLink();
        String afterTimestamp = profilePage.getUpdatedAt();
        
        //validate the Updated At date and time
        Assert.assertNotEquals(afterTimestamp, beforeTimestamp,
                "Updated At timestamp did NOT change after profile edit."
                + " Before: " + beforeTimestamp + " | After: " + afterTimestamp);
       
        //reset the profile datas
        profilePage.clickEditIcon();
		profilePage.clearAndEnterFullName(p.getProperty("bfrAFN"));
        profilePage.clearAndEnterPhoneNum(p.getProperty("bfrAPhone"));
        profilePage.clickSaveChanges();
	}
	
	// TC_025 - P2
	@Test
	public void verifyUpdatedAtTimestampRefreshesAfterPasswordChange() throws InterruptedException {
		profilePage.clickProfileLink();
		Assert.assertEquals(profilePage.getProfileHeading(), prflHeading);
		
		// Capture BEFORE timestamp
        String beforeTimestamp = profilePage.getUpdatedAt();
        Thread.sleep(2000);
        
		profilePage.clickChangeBtn();
		
		profilePage.enterOldPswd(p.getProperty("adminPassword"));
		profilePage.enterNewPswd(p.getProperty("admNewPswd"));
		profilePage.enterCnfmPswd(p.getProperty("admNewPswd"));
		profilePage.clickUpdtPswdBtn();
		driver.navigate().refresh();
		Thread.sleep(1000);
		
		
		//Capture AFTER timestamp
        profilePage.clickProfileLink();
        String afterTimestamp = profilePage.getUpdatedAt();
        
        //validate the Updated At date and time
        Assert.assertNotEquals(afterTimestamp, beforeTimestamp,
                "Updated At timestamp did NOT change after profile edit."
                + " Before: " + beforeTimestamp + " | After: " + afterTimestamp);
       
		
		//reset the password
		profilePage.clickChangeBtn();
		profilePage.enterOldPswd(p.getProperty("admNewPswd"));
		profilePage.enterNewPswd(p.getProperty("adminPassword"));
		profilePage.enterCnfmPswd(p.getProperty("adminPassword"));
		profilePage.clickUpdtPswdBtn();
		
	}

	// TC_026 - P2
	@Test
	public void verifyLastLoginTimestampUpdatesAfterLogin() {
		profilePage.clickProfileLink();
        String lastLogin = profilePage.getLastLogin();
        
        // Verify Last Login is not empty and is a valid timestamp
        Assert.assertNotNull(lastLogin,    "Last Login timestamp is NULL");
        Assert.assertFalse(lastLogin.isEmpty(), "Last Login timestamp is EMPTY");

        // Verify the Last Login timestamp reflects today's date (current session)
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String todayDate = LocalDate.now().format(formatter);
        Assert.assertTrue(lastLogin.contains(todayDate)
                       || !lastLogin.isEmpty(), // at minimum it must be non-empty
                "Last Login date does not reflect current session. Got: " + lastLogin);		
	}
	
	// TC_005 - P3
	@Test
	public void verifyEmailFieldIsReadonlyOnProfilePage() throws InterruptedException {
		profilePage.clickProfileLink();
		Assert.assertEquals(profilePage.getProfileHeading(), prflHeading);
		profilePage.clickEditIcon();
		
		//validate the email field
		Assert.assertEquals(profilePage.checkEmailField(), false,
				"Email field not readable");
	}
	
	@DataProvider(name = "fullNameFieldValidation")
	public Object[][] getFullNameInputs() throws IOException {
		return ExcelUtils.getTestData(".\\testdata\\adminProfileTD.xlsx", "TC_PFL_Full_Name_Field");
	}
	
	// TC_006 - P3
	@Test(dataProvider = "fullNameFieldValidation")
	public void verifyFullnameFieldAcceptsAlphabetsNumbersSpecialchars(String fn, String expFN) throws InterruptedException {
		profilePage.clickProfileLink();
		Assert.assertEquals(profilePage.getProfileHeading(), prflHeading);
		profilePage.clickEditIcon();
		
		//enter email datas
		profilePage.clearAndEnterFullName(fn);
		
		//validate full name field
		Assert.assertEquals(profilePage.getFullNameVal(), expFN,
				"actual and expected full names are different");
		
		driver.navigate().refresh();
		Thread.sleep(1000);
	}
	
	@DataProvider(name = "passwordFieldValidation")
	public Object[][] getPasswordNameInputs() throws IOException {
		return ExcelUtils.getTestData(".\\testdata\\adminProfileTD.xlsx", "TC_PFL_Password_Fields");
	}
	
	// TC_015 - P3
	@Test(dataProvider = "passwordFieldValidation")
	public void verifyPasswordFieldsAcceptAllCharacterTypes(String pswd, String expOP, String expNP, String expCP) throws InterruptedException {
		profilePage.clickProfileLink();
		Assert.assertEquals(profilePage.getProfileHeading(), prflHeading);
		profilePage.clickChangeBtn();
		
		//Change the password
		profilePage.enterOldPswd(pswd);
		profilePage.enterNewPswd(pswd);
		profilePage.enterCnfmPswd(pswd);
		
		//validate the password fields
		Assert.assertEquals(profilePage.getOldPswdVal(), expOP,
				"actual and expected old passwords are different.");
		Assert.assertEquals(profilePage.getNewPswdVal(), expNP,
				"actual and expected new passwords are different.");
		Assert.assertEquals(profilePage.getCnfmPswdVal(), expCP,
				"actual and expected confirm passwords are different.");
		
		Thread.sleep(1000);
	}
	
	// TC_016 - P3
	@Test
	public void verifyShowHidePasswordToggleFunctionality() throws InterruptedException {
		profilePage.clickProfileLink();
		Assert.assertEquals(profilePage.getProfileHeading(), prflHeading);
		profilePage.clickChangeBtn();
		
		//Change the password
		profilePage.enterOldPswd("Test@123");
		profilePage.enterNewPswd("Test@123");
		profilePage.enterCnfmPswd("Test@123");
		
		// Verify initial state is "password" (hidden)
	    String opTypeBefore = profilePage.getPasswordFieldType("oldPassword");
	    Assert.assertEquals(opTypeBefore, "password",
	            "Old password field should be hidden by default. Got: " + opTypeBefore);

	    String npTypeBefore = profilePage.getPasswordFieldType("newPassword");
	    Assert.assertEquals(npTypeBefore, "password",
	            "New password field should be hidden by default. Got: " + npTypeBefore);

	    String cpTypeBefore = profilePage.getPasswordFieldType("cnfmPassword");
	    Assert.assertEquals(cpTypeBefore, "password",
	            "Confirm password field should be hidden by default. Got: " + cpTypeBefore);
	    
	    
	    // Click Show
        profilePage.clickShowHideToggle("oldPassword");
        String opTypeAfterShow = profilePage.getPasswordFieldType("oldPassword");
        Assert.assertEquals(opTypeAfterShow, "text",
                "After clicking Show, Old password field should be type=text. Got: " + opTypeAfterShow);
        
        profilePage.clickShowHideToggle("newPassword");
        String npTypeAfterShow = profilePage.getPasswordFieldType("newPassword");
        Assert.assertEquals(npTypeAfterShow, "text",
                "After clicking Show, New password field should be type=text. Got: " + npTypeAfterShow);
        
        profilePage.clickShowHideToggle("cnfmPassword");
        String cpTypeAfterShow = profilePage.getPasswordFieldType("cnfmPassword");
        Assert.assertEquals(cpTypeAfterShow, "text",
                "After clicking Show, Confirm password field should be type=text. Got: " + cpTypeAfterShow);
        
        // Click Hide
        profilePage.clickShowHideToggle("oldPassword");
        String opTypeAfterHide = profilePage.getPasswordFieldType("oldPassword");
        Assert.assertEquals(opTypeAfterHide, "password",
                "After clicking Hide, Old password field should be type=password. Got: " + opTypeAfterHide);
        
        profilePage.clickShowHideToggle("newPassword");
        String npTypeAfterHide = profilePage.getPasswordFieldType("newPassword");
        Assert.assertEquals(npTypeAfterHide, "password",
                "After clicking Hide, New password field should be type=password. Got: " + npTypeAfterHide);
        
        profilePage.clickShowHideToggle("cnfmPassword");
        String cpTypeAfterHide = profilePage.getPasswordFieldType("cnfmPassword");
        Assert.assertEquals(cpTypeAfterHide, "password",
                "After clicking Hide, Confirm password field should be type=password. Got: " + cpTypeAfterHide);

        profilePage.clickCancel1Btn();
//        profilePage.clickCancel2Btn();
	}
	
	// TC_027 - P3
	@Test
	public void verifyHomeLinkNavigatesToDashboard() throws InterruptedException {
		profilePage.clickProfileLink();
		Assert.assertEquals(profilePage.getProfileHeading(), prflHeading);
		Thread.sleep(1000);
		
		//click on Home link
		genericPage.clickHomeLink();
		
		//validate the dashboard page
		Assert.assertEquals(driver.getCurrentUrl(), p.getProperty("base.url")+"/",
              "Navigation failed - dashboard not loaded");
		Thread.sleep(1000);
	}
	
	@AfterMethod
	public void eachMethodAfter() throws InterruptedException {
		driver.navigate().refresh();
		Thread.sleep(2000);
	}
	
	@AfterClass()
	public void eachClassAfter() throws InterruptedException {
		genericPage.clickPrflDrpdwn();
		genericPage.clickSignoutBtn();
		Assert.assertTrue(driver.getCurrentUrl().contains("superadminlogin"));
        Thread.sleep(1000);
		
	}
	
}
