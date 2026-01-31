package TestNG_Example2;

import org.testng.annotations.Test;
import org.testng.annotations.Test;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;

public class loginLogoutParameters {
	WebDriver driver;

	@BeforeMethod
	@Parameters({ "browser" })
	public void setupBrowser(String brow) {

		driver = baseFile.setDriver(brow);
	}

	@Test
	public void validLogin() {
		// login.
		driver.get("http://www.practice.bpbonline.com/");
		driver.findElement(By.linkText("My Account")).click();
		driver.findElement(By.name("email_address")).sendKeys("bpb@bpb.com");
		driver.findElement(By.name("password")).sendKeys("bpb@123");
		driver.findElement(By.xpath("//*[@id='tdb5']")).click();
		if (driver.getPageSource().contains("My Account Information")) {
			// log off action
			driver.findElement(By.linkText("Log Off")).click();
			driver.findElement(By.linkText("Continue")).click();
			Reporter.log("User information is valid");
		} else {
			Reporter.log("User information is invalid");
		}

	}

	@AfterMethod
	public void cleanUp() {
		// close the browser
		driver.close();
	}

}
