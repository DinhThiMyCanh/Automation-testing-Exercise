package Element_Locator;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import Intialization.init;

public class findElements extends init {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		Setup();
		driver.get("https://vi.wikipedia.org");
		List<WebElement> elements = driver.findElements(By.xpath("//button"));
		
		//List<WebElement> elements = driver.findElements(By.tagName("h2")); 
		
				/*for (int i=0; i<title.size(); i++)
				{
					System.out.println(title.get(i).getText());
				}*/
				for (WebElement element: elements)
				{
					System.out.println(element.getText());
				}
				
				System.out.println("Chay hoan tat!!!");
				Thread.sleep(2000);
				driver.quit();
		TearDowwn();

	}

}
