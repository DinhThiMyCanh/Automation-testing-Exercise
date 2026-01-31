package Page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	private WebDriver driver;

	// Constructor of the class
	public LoginPage(WebDriver driver) {
        this.driver = driver;
     }

	// The login page contains several HTML elements that will be represented as
	// WebElements.
	// The locators for these elements should only be defined once.
	By myaccount = By.linkText("My Account");
	By usernameLocator = By.name("email_address");
	By passwordLocator = By.name("password");
	By loginButtonLocator = By.xpath("//*[@id='tdb5']");
	
	//clcik chuột vào nút My Account
	public LoginPage clickMyAccount() {
		driver.findElement(myaccount).click();
		return this;
	}
	
	//Nhập UserName
	public LoginPage typeUsername(String username) {
		driver.findElement(usernameLocator).sendKeys(username);
		return this;
	}
	//Nhập Password
	public LoginPage typePassword(String password) {
		driver.findElement(passwordLocator).sendKeys(password);
		return this;
	}

	//Nhấn nút Submit
	public LoginPage submitLogin() {
		driver.findElement(loginButtonLocator).submit();
		return this;
	}
	
	//Xác thực login
	public boolean validateLogin(String text) { 
		if (driver.getPageSource().contains(text)) {
			return true;
		}
		else {
			return false;
		}
	}
	
	//Thực hiện thao tác Login
	public LoginPage loginAs(String username, String password) {
		typeUsername(username);
		typePassword(password);
		return submitLogin();
	}
}
