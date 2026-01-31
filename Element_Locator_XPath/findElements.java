package Element_Locator_XPath;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class findElements {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		/*
		 * Tìm tất cả các phần tử có thẻ /a
		 */
		WebDriver driver = new EdgeDriver();
		String url1 ="http://practice.bpbonline.com/";
		driver.get(url1);
		driver.manage().window().maximize();
		
		//Tìm tất cả các Element có thẻ <a> trong HTML
		List<WebElement> allLinks = driver.findElements(By.xpath("//a"));
		for (WebElement link:allLinks)
			System.out.println(link.getText());
		
		Thread.sleep(2000);
		driver.close();
	}

}
