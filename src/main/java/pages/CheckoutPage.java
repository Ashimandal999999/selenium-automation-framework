package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utils.WaitUtils;

public class CheckoutPage {

    WebDriver driver;

    By checkoutButton = By.id("checkout");
    By firstName = By.id("first-name");
    By lastName = By.id("last-name");
    By postalCode = By.id("postal-code");
    By continueButton = By.id("continue");

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickCheckout() {
        WaitUtils.clickElement(driver, checkoutButton);
    }

    public void enterFirstName(String name) {
        WaitUtils.sendKeys(driver, firstName, name);
    }

    public void enterLastName(String name) {
        WaitUtils.sendKeys(driver, lastName, name);
    }

    public void enterPostalCode(String code) {
        WaitUtils.sendKeys(driver, postalCode, code);
    }

    public void clickContinue() {
        WaitUtils.clickElement(driver, continueButton);
    }
}