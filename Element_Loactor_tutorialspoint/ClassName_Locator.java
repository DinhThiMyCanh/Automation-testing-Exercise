package Element_Loactor_tutorialspoint;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClassName_Locator {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		// Initiate the Webdriver
	      WebDriver driver = new ChromeDriver();
	      
	      // adding implicit wait of 20 secs
	      driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
	      
	      // Opening the webpage where we will identify button to click
	      driver.get("https://www.tutorialspoint.com/selenium/practice/buttons.php");

	      // Identify button with class name to click (Click Me)
	      WebElement i = driver.findElement(By.className("btn-primary"));
	      i.click();

	      // Get text after click (You have done a dynamic click)
	      WebElement e = driver.findElement(By.xpath("//*[@id='welcomeDiv']"));
	      String text = e.getText();
	      System.out.println("Text is: " + text);
	      
	      Thread.sleep(2000);
	      // Closing browser
	      driver.quit();
	   }
}
