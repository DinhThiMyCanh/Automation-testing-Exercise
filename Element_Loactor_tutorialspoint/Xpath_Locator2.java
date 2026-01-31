package Element_Loactor_tutorialspoint;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_Locator2 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		/*
		 * Identify Element using the Nested findElement: 
		 * Xác định Element tử Xpath phần tử bên ngoài vào trong
		 * https://www.tutorialspoint.com/selenium/selenium_webdriver_finders.htm
		 */
		 // Initiate the Webdriver
	      WebDriver driver = new ChromeDriver();

	      // adding implicit wait of 15 secs
	   //   driver.manage().timeouts().implicitlyWait(15, TimeUnit.SECONDS);

	      // Opening the webpage      
	      driver.get("https://www.tutorialspoint.com/selenium/practice/selenium_automation_practice.php");

	      // identify element then click Elements
	      WebElement l = driver.findElement(By.xpath("//*[@id='headingOne']/button"));
	      l.click();
/*
	      // identify all elements under tagname ul (khung chứa textbox,checkbox,...) 
	      WebElement elements = driver.findElement(By.id("navMenus"));

	      // identify first li element under ul then click (mục TextBox)
	      WebElement element = elements.findElement(By.xpath("//li[1]/a"));
	      element.click();
	    */
	      
	      //Hoặc
	      // identify element with xpath
	   //   WebElement element = driver.findElement(By.xpath("//*[@id='navMenus']/li[1]/a"));
	   //   element.click();
	      
	      //Lấy lable 'TextBox' từ Form vào bên trong
	   //   WebElement e = driver.findElement(By.xpath("//*[@id='TextForm']/h1"));
	   //   System.out.println("Text is: " + e.getText());

	      Thread.sleep(2000);
	      // Closing browser
	    //  driver.quit();
	   }

}
