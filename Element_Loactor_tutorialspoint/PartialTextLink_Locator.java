package Element_Loactor_tutorialspoint;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PartialTextLink_Locator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 //Initiate the Webdriver
	      WebDriver driver = new ChromeDriver();

	      //adding implicit wait of 10 secs
	      driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);

	      // launch a URL
	      driver.get("https://www.tutorialspoint.com/selenium/practice/links.php");

	      // Identify link with tagname partial link text
	      WebElement t = driver.findElement(By.partialLinkText("Bad"));

	      // then click
	      t.click();

	      // Get the text
	      WebElement e = driver.findElement(By.xpath("/html/body/main/div/div/div[2]/div[4]"));
	      String text = e.getText();
	      System.out.println("Text is: " + text);
	      
	      // Closing browser
	      driver.quit();
	   }


}
