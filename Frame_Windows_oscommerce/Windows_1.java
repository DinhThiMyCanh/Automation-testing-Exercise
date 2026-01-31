package Frame_Windows_oscommerce;

import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Windows_1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new FirefoxDriver();
	    driver.get("http://www.timesofindia.indiatimes.com//");
	    Set<String> allWH=driver.getWindowHandles();
	    int count=allWH.size();
	    System.out.println(count);
	    for(String wh:allWH)
	    {
	      driver.switchTo().window(wh);
	      String title=driver.getTitle();
	      System.out.println(title);
	      driver.close();
	    }

	}

}
