package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class CartPage {

    WebDriver driver;

    By cartTitle = By.className("title");
    By cartItem = By.className("cart_item");

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getCartTitle() {
        return WaitUtils.waitForElement(driver, cartTitle).getText();
    }

    public int getCartItemsCount() {
        return driver.findElements(cartItem).size();
    }
}

