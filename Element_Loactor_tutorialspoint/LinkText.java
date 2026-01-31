package Element_Loactor_tutorialspoint;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LinkText {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		 //Initiate the Webdriver
	      WebDriver driver = new ChromeDriver();

	      //adding implicit wait of 10 secs
	      driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);

	      // launch a URL
	      driver.get("https://www.tutorialspoint.com/selenium/practice/links.php");

	      // Identify link with tagname link text
	      WebElement t = driver.findElement(By.linkText("Created"));

	      // then click
	      t.click();

	      // Get the text
	      WebElement e = driver.findElement(By.xpath("/html/body/main/div/div/div[2]/div[1]"));
	      String text = e.getText();
	      System.out.println("Text is: " + text);
	      
	      Thread.sleep(2000);
	      // Close browser
	      driver.quit();
	   }

}
