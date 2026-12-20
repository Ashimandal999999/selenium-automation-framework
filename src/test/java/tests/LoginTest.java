package tests;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import base.BaseTest;
import pages.LoginPage;
import utils.ConfigReader;

import org.testng.Assert;
import pages.HomePage;
import org.testng.annotations.BeforeMethod;
public class LoginTest extends BaseTest {

	

	@Test(
	    dataProvider = "loginData",
	    dataProviderClass = TestData.class,
	    groups = {"smoke"},
	    priority = 1
	)
	public void verifyLoginPage(String username, String password) {

	    

	    // Tumhara existing login test code yahan same rahega
		SoftAssert softAssert = new SoftAssert();
    	LoginPage login = new LoginPage(driver);
    	login.enterUsername(username);
    	login.enterPassword(password);
    	login.clickLogin();
    	System.out.println("Current URL: " + driver.getCurrentUrl());
    	HomePage home = new HomePage(driver);
    	String actualTitle = home.getProductsTitle();

    	//Assert.assertTrue(false, "Hard Assertion Failed");

    	//System.out.println("This line will not execute");

    	softAssert.assertEquals(actualTitle, "Products");
    	
    	String currentUrl = driver.getCurrentUrl();
    	softAssert.assertTrue(currentUrl.contains("inventory.html"),
    	        "Login failed!");

    	System.out.println("Current URL: " + currentUrl);
    	softAssert.assertAll();
        
    }
	@Test(priority = 2, groups = {"Regression"})
	public void verifyPageTitle() {

	    String title = driver.getTitle();

	    Assert.assertEquals(title, "Swag Labs");

	    System.out.println("Page title verified");
	}
	@Test(priority = 3, groups = {"smoke"})
	public void verifyInvalidLogin() {

	    LoginPage login = new LoginPage(driver);

	    login.enterUsername("wrong_user");
	    login.enterPassword("wrong_password");
	    login.clickLogin();

	    String error = login.getErrorMessage();

	    Assert.assertTrue(error.contains("Username and password do not match"),
	            "Error message not displayed!");

	    System.out.println("Invalid login verified successfully");
	}
	
	
	
}