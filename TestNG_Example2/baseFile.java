package TestNG_Example2;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class baseFile {
	static WebDriver driver;
	public static WebDriver setDriver(String browserName) {
		switch (browserName) {
		case "chrome": {
			 driver= new ChromeDriver();
			 break;
		}
		case "firefox":{
			driver = new FirefoxDriver();
			break;
		}
		default:
			driver=null;
		}
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		return driver;
	}

}
