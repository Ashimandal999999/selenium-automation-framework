package pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import utils.WaitUtils;

public class InventoryPage {

    WebDriver driver;

    By productsTitle = By.className("title");
    By inventoryItems = By.className("inventory_item");
    By addToCartButton = By.id("add-to-cart-sauce-labs-backpack");
    By cartBadge = By.className("shopping_cart_badge");
    By shoppingCartLink = By.className("shopping_cart_link");

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getProductsTitle() {
        return WaitUtils.waitForElement(driver, productsTitle).getText();
    }

    public int getProductsCount() {
        WaitUtils.waitForElement(driver, inventoryItems);

        List<WebElement> products = driver.findElements(inventoryItems);

        return products.size();
    }

    public void addProductToCart() {
        WaitUtils.clickElement(driver, addToCartButton);
    }

    public String getCartCount() {
        return WaitUtils.waitForElement(driver, cartBadge).getText();
    }
    public void clickShoppingCart() {
        WaitUtils.clickElement(driver, shoppingCartLink);

        WaitUtils.waitForElement(
                driver, By.className("cart_list"));
    }
}