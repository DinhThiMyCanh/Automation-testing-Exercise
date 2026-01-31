package Element_Loactor_tutorialspoint;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XPath_Locator3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/*
		 * Identify Links Using the findElements Method
		 * Xác định tất cả các Links qua tagName 'a'
		 */
		
		 // Initiate the Webdriver
	      WebDriver driver = new ChromeDriver() ;

	      // adding implicit wait of 10 secs
	      driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);

	      // Opening the webpage where we will count the links
	      driver.get("https://www.tutorialspoint.com/selenium/practice/links.php" ) ;

	      // Retrieve all links using locator By.tagName and storing in List: số lượng các thẻ a
	      List<WebElement> totalLnks = driver.findElements(By.tagName("a") );
	      System.out.println( "Total number of links: " + totalLnks.size() ) ;

	      // Running loop through list of web elements
	      for( int j = 0; j < totalLnks.size(); j ++){
	         if( totalLnks.get(j).getText().equalsIgnoreCase("Bad Request") ) {
	            totalLnks.get(j).click() ;
	            break ;
	         }
	      }
		  
	      // get text của dòng chữ xuất hiện khi click vào mục Bad Request
	      WebElement t = driver.findElement
	         (By.xpath("/html/body/main/div/div/div[2]/div[4]"));
	      System.out.println("Text is: " + t.getText());

	      // Closing browser
	      driver.quit();
	}

}
