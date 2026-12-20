package pages;


import org.openqa.selenium.By;
import utils.WaitUtils;
import org.openqa.selenium.WebDriver;

	public class LoginPage {

	    WebDriver driver;

	    By username = By.id("user-name");
	    By password = By.id("password");
	    By loginButton = By.id("login-button");
	    By errorMessage = By.cssSelector("[data-test='error']");

	    public LoginPage(WebDriver driver) {
	        this.driver = driver;
	    }

	    public void enterUsername(String user) {
	        WaitUtils.sendKeys(driver, username, user);
	    }

	    public void enterPassword(String pass) {
	        WaitUtils.sendKeys(driver, password, pass);
	    }

	    public void clickLogin() {
	        WaitUtils.clickElement(driver, loginButton);
	    }
	    public String getErrorMessage() {
	        return WaitUtils.waitForElement(driver, errorMessage).getText();
	    }
}
