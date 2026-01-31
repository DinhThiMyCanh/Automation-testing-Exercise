package TestNG_DataProvider;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class LoginLogoutWithDataProvider {
	WebDriver driver;

	@Test(dataProvider = "logininformation")
	public void validLogin(String user, String pwd) {
		// login.
		driver.get("http://www.practice.bpbonline.com/");
		driver.findElement(By.linkText("My Account")).click();
		driver.findElement(By.name("email_address")).sendKeys(user);
		driver.findElement(By.name("password")).sendKeys(pwd);
		//driver.findElement(By.id("tdb1")).click(); không dùng được bằng id
		//Tìm và click Sign in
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

	@BeforeMethod
	@Parameters({ "browser" })
	public void setupBrowser(String brow) {
		driver = baseFile.setDriver(brow);
	}

	@AfterMethod
	public void cleanUp() throws InterruptedException {
		// close the browser
		Thread.sleep(20);
		driver.close();
	}

	@DataProvider(name = "logininformation")
	public Object[][] dpMethod() {
		String data[][] = new String[2][2];// declaring the 2D array with dimensions
		int i = 0;
		try {
			// parsing a CSV file into BufferedReader class constructor
			BufferedReader br = new BufferedReader(new FileReader("DataFiles\\login.csv"));
			String line = br.readLine();
			while (line != null)
			// returns a Boolean value
			{
				String[] userInfo = line.split(";"); //dùng phẩy hay ; tùy thuộc vào file .csv trên máy
				data[i][0] = userInfo[0];
				data[i][1] = userInfo[1];
				i++;
				line = br.readLine();
			}

		} catch (IOException e) {
			e.printStackTrace();
		}

		return data;
	}
}
