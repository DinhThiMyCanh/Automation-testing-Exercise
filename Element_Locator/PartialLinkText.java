package Element_Locator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class PartialLinkText {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new EdgeDriver();
		String url1 ="http://practice.bpbonline.com/";
		driver.get(url1);
		driver.manage().window().maximize();
		//Nếu linkText dài thì chọn PartialLinkText để lấy 1 text ngắn
		driver.findElement(By.partialLinkText("create")).click();
	}

}
