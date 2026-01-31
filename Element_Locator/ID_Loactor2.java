package Element_Locator;

import java.sql.Driver;
import java.util.concurrent.TimeUnit;

import javax.lang.model.element.Element;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ID_Loactor2 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		String url ="https://demoqa.com/text-box/";
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(3,TimeUnit.SECONDS);
	  /*  WebElement element = driver.findElement(By.id("submit"));
		if(element != null) {
		    System.out.println("Element found by ID");
		}*/
		
		WebElement element = driver.findElement(By.id("submit"));
		// Action can be performed on Button element
		element.submit();
		//element.click(); //không chạy được
		
		Thread.sleep(2000);
		driver.quit();

	}

}
