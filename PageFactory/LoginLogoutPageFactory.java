package PageFactory;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginLogoutPageFactory {
	WebDriver driver;
	Login loginPF;
	Logout logoffPF;

	@BeforeMethod
	public void beforeMethod() {
		// create instance of chrome
		driver = new ChromeDriver();
		loginPF = new Login(driver);
		logoffPF = new Logout(driver);
		// an implicit wait given for each command to search and object and perform
		// operation on it
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		// maximize window
		driver.manage().window().maximize();
	}

	@Test
	public void testLogin() throws Exception {
		driver.get("http://practice.bpbonline.com/");
		// login using page factory
		loginPF.clickAccount();
		loginPF.login("bpb@bpb.com", "bpb@123");
		// logoff using page factory
		logoffPF.logOff();
	}

	@AfterMethod
	public void afterMethod() {
		driver.quit();
	}

}
