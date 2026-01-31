package Element_Loactor_tutorialspoint;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XPath_Locator4 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		/*
		 * findElement Method with No Matching Element
		 * Tìm nhưng không có phần tử phù hợp.
		 * Chương trình quét hết nên chạy hơi chậm
		 */
		
		// Initiate the Webdriver
	      WebDriver driver = new ChromeDriver();

	      // adding implicit wait of 15 secs
	      driver.manage().timeouts().implicitlyWait(15, TimeUnit.SECONDS);

	      // Opening the webpage where we will identify element
	      driver.get("https://www.tutorialspoint.com/selenium/practice/links.php");

	      // Retrieve all elements using By.class name ul and storing in List
	      List<WebElement> total = driver.findElements(By.tagName("input"));
	      System.out.println( "Total number of elements with tagname input: " + total.size() ) ;

	      Thread.sleep(2000);
	      //Closing browser
	      driver.quit();
	   }
}
