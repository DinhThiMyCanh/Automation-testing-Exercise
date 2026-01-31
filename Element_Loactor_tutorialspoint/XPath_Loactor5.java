package Element_Loactor_tutorialspoint;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XPath_Loactor5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/*
		 * activeElement Method: Lấy phần tử đang được focus
		 * Lấy nội dung trong ô Full Name
		 */
		// Initiate the Webdriver
	      WebDriver driver = new ChromeDriver();
	      
	      // adding implicit wait of 15 secs
	      driver.manage().timeouts().implicitlyWait(15, TimeUnit.SECONDS);
	      
	      // launching URL
	      driver.get("https://www.tutorialspoint.com/selenium/practice/text-box.php");
	      
	      // Identify the input box with xpath locator
	      WebElement e = driver.findElement(By.xpath("//*[@id='fullname']"));
	      
	      // enter text in input box
	      e.sendKeys("Selenium");
	      
	      // Get the value of element in focus after switching driver context
	      String a = driver.switchTo().activeElement().getAttribute("value");
	      System.out.println("Value entered: " + a);
	      
	      // Closing browser
	      driver.quit();

	}

}
