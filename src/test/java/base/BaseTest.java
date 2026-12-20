package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import io.github.bonigarcia.wdm.WebDriverManager;
import utils.ConfigReader;
import org.testng.ITestResult;
import utils.ScreenshotUtils;


public class BaseTest {
	protected WebDriver driver;

	@BeforeMethod(alwaysRun = true)
    public void setup() {

        WebDriverManager.chromedriver().setup();

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get(ConfigReader.getProperty("url"));
    }

	@AfterMethod(alwaysRun = true)
	public void tearDown(ITestResult result) {

	    try {
	        if (result.getStatus() == ITestResult.FAILURE && driver != null) {
	            try {
	                ScreenshotUtils.captureScreenshot(driver, result.getName());
	            } catch (Exception e) {
	                System.out.println("Screenshot could not be captured: " + e.getMessage());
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