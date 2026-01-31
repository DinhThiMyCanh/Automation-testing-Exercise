package Intialization;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class init {
	public static WebDriver driver =null;
	
	public static void Setup() {
		 driver = new ChromeDriver();
		// driver.manage().timeouts().pageLoadTimeout(30, TimeUnit.SECONDS);//Neu bi loi qua thoi gian nay se out
		 driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
		 driver.manage().window().maximize();
		
	}
	public static void TearDowwn() throws Exception {
		Thread.sleep(2000);
		driver.quit();
	}

}
