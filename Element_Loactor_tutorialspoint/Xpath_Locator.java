package Element_Loactor_tutorialspoint;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_Locator {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		/*
		 * Xpath and Xpath Functions: Text(), starts-with()
		 * �?ây cũng sử dụng cho Dymanic WebElement: starts-with(), ends-with(), contains()
		 */
		
		//Initiate the Webdriver
	      WebDriver driver = new ChromeDriver();
	      
	      //adding implicit wait of 10 secs
	      driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);

	      // launch a URL
	      driver.get("https://www.tutorialspoint.com/selenium/practice/links.php");
	      
	      //Xpath of Link Home
	  //    WebElement e = driver.findElement(By.xpath("//a[@href='https://www.tutorialspoint.com/index.htm']"));
	    //  e.click();
	      
	      //or Xpath method: text() 
	    //  WebElement e = driver.findElement(By.xpath("//*[text()='Home']"));
	    //  e.click();
	      
	      //or Xpath method:  starts-with()
	      WebElement e = driver.findElement(By.xpath("//a[starts-with(@id, 'mov')]"));
	     
	      String text = e.getText();
	      System.out.println("Text is: " + text);
	      
	   //   Thread.sleep(2000);
	      // Closing browser
	    //  driver.quit();
	}

}
