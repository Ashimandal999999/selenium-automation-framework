package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import pages.InventoryPage;
import pages.CartPage;
import utils.WaitUtils;
import org.openqa.selenium.By;


public class CartTest extends BaseTest {

    @Test(groups = {"smoke"})
    public void verifyAddToCart() {

        LoginPage login = new LoginPage(driver);
        login.enterUsername("standard_user");
        login.enterPassword("secret_sauce");
        login.clickLogin();

        InventoryPage inventory = new InventoryPage(driver);
        inventory.addProductToCart();

        String cartCount = inventory.getCartCount();

        Assert.assertEquals(cartCount, "1",
                "Cart count is incorrect!");
        inventory.clickShoppingCart();
        CartPage cart = new CartPage(driver);

        String title = cart.getCartTitle();

        Assert.assertEquals(title, "Your Cart",
                "Cart page title is incorrect!");

        int itemsCount = cart.getCartItemsCount();

        Assert.assertEquals(itemsCount, 1,
                "Cart item count is incorrect!");

        System.out.println("Cart page verification successful");
        System.out.println("Add to Cart verified successfully");
    }
}