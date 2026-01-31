package POM_1;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginLogoutUsingPom {
	private WebDriver driver;

	@BeforeMethod
	public void setUp() throws Exception {
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
	}

	@Test
	public void test() throws Exception {
		driver.get("http://practice.bpbonline.com/");
		Login_Pom login = new Login_Pom(driver);
		Logout_Pom logout = new Logout_Pom(driver);

		login.clickMyAccount();
		login.loginAs("bpb@bpb.com", "bpb@123");
		login.validateLogin("My Account Information");
		logout.logOff();

	}

	@AfterMethod
	public void cleanup() {
		driver.quit();
	}
}
