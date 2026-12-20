package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utils.WaitUtils;

public class CheckoutOverviewPage {

    WebDriver driver;

    By overviewTitle = By.className("title");
    By finishButton = By.id("finish");
    By summaryTotal = By.className("summary_total_label");

    public CheckoutOverviewPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getOverviewTitle() {
        return WaitUtils.waitForElement(driver, overviewTitle).getText();
    }

    public String getTotalPrice() {
        return WaitUtils.waitForElement(driver, summaryTotal).getText();
    }

    public void clickFinish() {
        WaitUtils.clickElement(driver, finishButton);
    }
}