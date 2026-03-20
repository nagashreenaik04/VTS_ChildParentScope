package testCases.admin;


import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import pageObjects.admin.AdminGenericPage;
import pageObjects.admin.AdminLoginPage;
import pageObjects.admin.AdminProfilePage;
import testBase.BaseClass;
import utilities.DataProviders;

public class AdminLoginTest extends BaseClass{
	
	AdminLoginPage loginPage;
	AdminGenericPage genericPage;
	AdminProfilePage profilePage;
	
	String lgnHeading = "Super Admin Login";
	
	//Error messages
	String roleRestrictionErrorMsg = "Role does not match this account";
	
	@BeforeMethod
	public void lunchAdminPortal() {
		 // ── DEBUG: print state of driver and wait ────────────────────
	    System.out.println("DEBUG driver = " + driver);
	    System.out.println("DEBUG wait   = " + wait);
	    // ─────────────────────────────────────────────────────────────

		openPortal("superadmin");
		loginPage = new AdminLoginPage(driver,wait);
	}
	
	//common login method
	public void login(String email, String pswd) {
		
		try {
		
			if(lgnHeading.equals(loginPage.getLoginHeading())) {
				logger.info("Login page heading displayed properly.");
			}
			else {
				logger.info("Login page Heading not matched. Displayed as : "+ loginPage.getLoginHeading());
				Assert.fail();
			}
			
			loginPage.setEmail(email);
			logger.info("Email entered");
			loginPage.setPassword(pswd);
			logger.info("Password entered");
			loginPage.clickLogin();
			logger.info("Clicked Login");
		}
		catch(Exception e) {
			logger.info("Login Failed...", e);
			Assert.fail();
		}
	}
	
	// TC_002 - P1
	@Test
	public void validLoginTest() throws InterruptedException {

	    logger.info("*** Valid Login Test ***");
	    
	    try {
	        login(p.getProperty("adminEmail"), p.getProperty("adminPassword"));
	        Thread.sleep(1000);
	        String currentUrl = driver.getCurrentUrl();
	        Assert.assertEquals(currentUrl, p.getProperty("base.url")+"/",
	                            "Login failed - dashboard not loaded");
	        
	        genericPage = new AdminGenericPage(driver,wait);
	        genericPage.clickPrflDrpdwn();
	        genericPage.clickSignoutBtn();
	        Thread.sleep(1000);
	        Assert.assertTrue(driver.getCurrentUrl().contains("superadminlogin"));
	        
	    } catch (AssertionError e) {
	        logger.error("Assertion failed: ", e);  // prints stack trace in console
	        throw e;  // important: rethrow so TestNG marks test as failed
	    }

	    logger.info("*** Test Finished ***");
	}
	
	// TC_006 - P1
	@Test
	public void roleRestrictionLoginTest() throws InterruptedException {
		logger.info("*** Role Restriction Login Test ***");
		try {
			login(p.getProperty("oprEmail"), p.getProperty("oprPassword"));
			Thread.sleep(1000);
			Assert.assertEquals(loginPage.getErrMsg(), roleRestrictionErrorMsg);			
		}
		catch(AssertionError e) {
			logger.error("Assertion failed", e);
			throw e;
		}
		logger.info("*** Test Finished ***");
	}
	
	// TC_003,  TC_004,  TC_005,  TC_008,  TC_009,  TC_010 - P1
	@Test(dataProvider = "AdminLoginData", dataProviderClass = DataProviders.class )
	public void invalidLoginTest(String email, String pwd, String errMsg) throws InterruptedException {
		
		logger.info("*** Invalid Login Test ***");
		
		try {
			login(email,pwd);
			Thread.sleep(1000);
			Assert.assertEquals(loginPage.getErrMsg(), errMsg);
			Thread.sleep(1000);
		}
		catch(AssertionError e)
		{
			logger.error("Assertion failed", e);
			throw e;
		}
		logger.info("*** Test Finished ***");
	}
	
	// TC_0013 - P3
	@Test
	public void updatedPasswordLoginTest() throws InterruptedException {
		logger.info("*** Updated Passwod Login Test ***");
		
		try {
			login(p.getProperty("adminEmail"), p.getProperty("adminPassword"));
			Thread.sleep(1000);
			String currentUrl = driver.getCurrentUrl();
	        Assert.assertEquals(currentUrl, p.getProperty("base.url")+"/",
	                            "Login failed - dashboard not loaded");
	        Thread.sleep(1000);
	        genericPage = new AdminGenericPage(driver,wait);
	        //Navigate to the Profile page
	        profilePage = new AdminProfilePage(driver,wait);
	        profilePage.clickProfileLink();
	        logger.info("Navigated to the Profile Page.");
	        Thread.sleep(1000);
	        Assert.assertTrue(driver.getCurrentUrl().contains("profile"));
	        profilePage.clickChangeBtn();
	        profilePage.enterOldPswd(p.getProperty("adminPassword"));
	        profilePage.enterNewPswd(p.getProperty("admNewPswd"));
	        profilePage.enterCnfmPswd(p.getProperty("admNewPswd"));
	        Thread.sleep(1000);
	        profilePage.clickUpdtPswdBtn();
	        
	        genericPage.clickPrflDrpdwn();
	        genericPage.clickSignoutBtn();
	        Assert.assertTrue(driver.getCurrentUrl().contains("superadminlogin"));
	        Thread.sleep(1000);
	        login(p.getProperty("adminEmail"),p.getProperty("admNewPswd"));
	        Thread.sleep(1000);
	        profilePage.clickProfileLink();
	        logger.info("Navigated to the Profile Page.");
	        Assert.assertTrue(driver.getCurrentUrl().contains("profile"));
	        Thread.sleep(2000);
	        profilePage.clickChangeBtn();
	        profilePage.enterOldPswd(p.getProperty("admNewPswd"));
	        profilePage.enterNewPswd(p.getProperty("adminPassword"));
	        profilePage.enterCnfmPswd(p.getProperty("adminPassword"));
	        profilePage.clickUpdtPswdBtn(); 
	        
	        genericPage.clickPrflDrpdwn();
	        genericPage.clickSignoutBtn();
	        Assert.assertTrue(driver.getCurrentUrl().contains("superadminlogin"));
	        	
		}
		catch(AssertionError e) {
			logger.error("Assertion failed", e);
			throw e;
		}
		catch(Exception e) {
			logger.error("Failed Test",e);
			Assert.fail();
		}
	}
	
	// TC_012 - P3
	@Test
	public void passwordEyeIconFunctionalityInLoginTest() {
		logger.info("*** Password Eye icon Functionality in Login Test ***");
		
		try {
			loginPage = new AdminLoginPage(driver,wait);
			Assert.assertEquals(loginPage.getPasswordAttributeType(), "password");
			loginPage.setPassword("admin");
			logger.info("Password hided");
			loginPage.clickEyeIcon();
			logger.info("clicked on the eye icon()");
			Assert.assertEquals(loginPage.getPasswordAttributeType(), "text");
			logger.info("Password is visiable in the text format");
			loginPage.clickEyeIcon();
			logger.info("clicked on the eye icon()");
			Assert.assertEquals(loginPage.getPasswordAttributeType(), "password");
		}
		catch(AssertionError e){
			logger.error("Assertion failed", e);
			throw e;
		}
		catch(Exception e) {
			logger.error("Failed Test", e);
		}
	}

}
