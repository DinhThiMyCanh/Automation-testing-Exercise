package Base;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class BaseFile {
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
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		return driver;
	}

}
