package Test_Browers;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Shop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
			String url ="https://shopee.vn/";
			
			driver.navigate().to(url);
			driver.manage().window().maximize();
			driver.findElement(By.xpath("//div[@class='home-category-list']//li[1]//a[1]//div[1]//div[2]//div[1]")).click();
		//	driver.close();

	}

}
