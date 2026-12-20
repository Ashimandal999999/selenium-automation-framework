package utils;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitUtils {

    public static WebElement waitForElement(
            WebDriver driver, By locator) {

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(10));

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public static void clickElement(
            WebDriver driver, By locator) {

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(10));

        wait.until(
                ExpectedConditions.elementToBeClickable(locator)).click();
    }

    public static void sendKeys(
            WebDriver driver, By locator, String value) {

        WebElement element = waitForElement(driver, locator);
        element.clear();
        element.sendKeys(value);
    }
}