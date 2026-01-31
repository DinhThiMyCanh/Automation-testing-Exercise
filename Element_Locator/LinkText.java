package Element_Locator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class LinkText {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new EdgeDriver();
		String url1 ="http://practice.bpbonline.com/";
		driver.get(url1);
		driver.manage().window().maximize();
		
		driver.findElement(By.linkText("create an account")).click();
		
		//driver.close();

	}

}
