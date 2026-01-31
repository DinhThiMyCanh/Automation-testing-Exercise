package Element_Loactor_tutorialspoint;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ID_Locator {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		/*
		 * Demo:https://www.tutorialspoint.com/selenium/selenium_locators.htm
		 */
		 // Initiate the Webdriver
	      WebDriver driver = new ChromeDriver();
	      
	      // adding implicit wait of 20 secs
	      driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
	      
	      // Opening the webpage where we will identify edit box enter text
	      driver.get("https://www.tutorialspoint.com/selenium/practice/selenium_automation_practice.php");
	      
	      // Identify the search box with id locator then enter text Selenium
	      WebElement i = driver.findElement(By.id("name"));
	      i.sendKeys("Selenium");
	      
	      // Get the value entered
	      String text = i.getAttribute("value");
	      System.out.println("Entered text is: " + text);
	      
	      Thread.sleep(2000);
	      // Close browser
	      driver.quit();

	}

}
