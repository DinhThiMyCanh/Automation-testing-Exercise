package Element_Loactor_tutorialspoint;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Tag_Name {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		 //Initiate the Webdriver
	      WebDriver driver = new ChromeDriver();
	      
	      //adding implicit wait of 10 secs
	      driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);

	      // launch a URL
	      driver.get("https://www.tutorialspoint.com/selenium/practice/selenium_automation_practice.php");

	      // Identify input box with tagname locator (textbox Name)
	      WebElement t = driver.findElement(By.tagName("input"));

	      // then enter text
	      t.sendKeys("Java");

	      // Get the value entered
	      String text = t.getAttribute("value");
	      System.out.println("Entered text is: " + text);
	      
	      Thread.sleep(2000);
	      // Closing browser
	      driver.quit();
	   }

}
