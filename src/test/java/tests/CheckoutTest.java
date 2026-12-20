package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import pages.InventoryPage;
import pages.CartPage;
import pages.CheckoutPage;
import pages.CheckoutOverviewPage;

public class CheckoutTest extends BaseTest {

    @Test(groups = {"smoke"})
    public void verifyCheckout() {

        // Login
        LoginPage login = new LoginPage(driver);
        login.enterUsername("standard_user");
        login.enterPassword("secret_sauce");
        login.clickLogin();

        // Add product to cart
        InventoryPage inventory = new InventoryPage(driver);
        inventory.addProductToCart();
        inventory.clickShoppingCart();

        // Verify cart
        CartPage cart = new CartPage(driver);

        Assert.assertEquals(cart.getCartTitle(), "Your Cart");
        Assert.assertEquals(cart.getCartItemsCount(), 1);

        // Checkout
        CheckoutPage checkout = new CheckoutPage(driver);
        checkout.clickCheckout();

        checkout.enterFirstName("Ashish");
        checkout.enterLastName("Mandal");
        checkout.enterPostalCode("110001");
        checkout.clickContinue();

        // Verify overview
        CheckoutOverviewPage overview =
                new CheckoutOverviewPage(driver);

        Assert.assertEquals(
                overview.getOverviewTitle(),
                "Checkout: Overview"
        );

        Assert.assertTrue(
                overview.getTotalPrice().contains("Total:"),
                "Total price is not displayed!"
        );

        overview.clickFinish();

        // Verify order completion
        Assert.assertEquals(
                driver.findElement(
                        org.openqa.selenium.By.className("complete-header")
                ).getText(),
                "Thank you for your order!"
        );

        System.out.println("Checkout completed successfully!");
    }
}
