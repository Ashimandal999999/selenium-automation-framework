package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import pages.InventoryPage;

public class InventoryTest extends BaseTest {

    @Test(groups = {"smoke"})
    public void verifyProductsCount() {

        LoginPage login = new LoginPage(driver);
        login.enterUsername("standard_user");
        login.enterPassword("secret_sauce");
        login.clickLogin();

        InventoryPage inventory = new InventoryPage(driver);
        int count = inventory.getProductsCount();

        Assert.assertEquals(count, 6,
                "Products count is incorrect!");

        System.out.println("Total products: " + count);
    }
}
