package TestNG_DataProvider;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class baseFile {
	static WebDriver driver;

	public static WebDriver setDriver(String browserName) {
		if(browserName.equals("chrome")) {
			 driver= new ChromeDriver();
			 driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
		}else {
			driver=null;
		}
	 
	  return driver;
	}
}
