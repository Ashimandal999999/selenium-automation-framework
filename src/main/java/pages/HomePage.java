package pages;

import org.openqa.selenium.WebDriver;
import java.util.List;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;

import utils.WaitUtils;

import java.time.Duration;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class HomePage {

    WebDriver driver;
    WebDriverWait wait;


    By productsTitle = By.className("title");
    By menuButton = By.id("react-burger-menu-btn");
    By logoutButton = By.id("logout_sidebar_link");
    By inventoryItems = By.className("inventory_item");
    By addToCartButton = By.id("add-to-cart-sauce-labs-backpack");
    By cartBadge = By.className("shopping_cart_badge");

    public HomePage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public String getProductsTitle() {
        return wait.until(
        		ExpectedConditions
            .visibilityOfElementLocated(productsTitle)
        ).getText();
    }
    public void clickMenu() {
        WaitUtils.clickElement(driver, menuButton);
    }

    public void clickLogout() {
        WaitUtils.clickElement(driver, logoutButton);
    }
    public int getProductsCount() {

        wait.until(
            ExpectedConditions.visibilityOfElementLocated(inventoryItems)
        );

        List<WebElement> products = driver.findElements(inventoryItems);

        return products.size();
    }
    public void addProductToCart() {
        WaitUtils.clickElement(driver, addToCartButton);
    }

    public String getCartCount() {
        return WaitUtils.waitForElement(driver, cartBadge).getText();
    }
}