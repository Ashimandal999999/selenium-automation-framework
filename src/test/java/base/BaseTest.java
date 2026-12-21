
package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.ITestResult;

import io.github.bonigarcia.wdm.WebDriverManager;

import utils.ConfigReader;
import utils.ScreenshotUtils;

public class BaseTest {

    protected WebDriver driver;

    @BeforeMethod(alwaysRun = true)
    public void setup() {

        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();

        if (Boolean.getBoolean("headless")
                || "true".equalsIgnoreCase(System.getenv("CI"))) {

            options.addArguments("--headless=new");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--disable-gpu");
            options.addArguments("--window-size=1920,1080");
            options.addArguments("--disable-extensions");
        }

        driver = new ChromeDriver(options);

        driver.manage().window().maximize();

        driver.get(ConfigReader.getProperty("url"));
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {

        try {

            if (result.getStatus() == ITestResult.FAILURE
                    && driver != null) {

                try {
                    ScreenshotUtils.captureScreenshot(
                            driver, result.getName());

                } catch (Exception e) {
                    System.out.println(
                            "Screenshot could not be captured: "
                                    + e.getMessage());
                }
            }

        } finally {

            if (driver != null) {

                try {
                    System.out.println("CLOSING BROWSER");
                    driver.quit();

                } catch (Exception e) {
                    System.out.println("Browser was already closed.");
                }

                driver = null;
            }
        }
    }
}
