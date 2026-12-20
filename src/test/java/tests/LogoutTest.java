package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import pages.HomePage;
import utils.WaitUtils;
import org.openqa.selenium.By;

public class LogoutTest extends BaseTest {

    @Test(groups = {"smoke"})
    public void verifyLogout() {

        LoginPage login = new LoginPage(driver);
        login.enterUsername("standard_user");
        login.enterPassword("secret_sauce");
        login.clickLogin();

        HomePage home = new HomePage(driver);
        home.clickMenu();
        home.clickLogout();

        Assert.assertTrue(
                WaitUtils.waitForElement(driver, By.id("login-button")).isDisplayed(),
                "Logout failed!"
        );

        System.out.println("Logout verified successfully");
    }
}