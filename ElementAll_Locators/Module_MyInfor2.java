package ElementAll_Locators;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import Intialization.init;

public class Module_MyInfor2 extends init {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		/*
		 * Chạy chậm
		 * Liệt kê các button
		 * Bước 1: �?ăng nhập
		 * Bước 2: Ch�?n mục Admin
		 * Bước 3: Liệt kê tất cả các button
		 */
		Setup();
		driver.navigate().to("https://opensource-demo.orangehrmlive.com");
	
		//Login 
		driver.findElement(By.name("username")).sendKeys("Admin");
	    driver.findElement(By.name("password")).sendKeys("admin123");
		driver.findElement(By.cssSelector("[type='submit']")).click();
		
		//Ch�?n Admin
		driver.findElement(By.linkText("Admin")).click();
		Thread.sleep(3000);
		
		
		List<WebElement> elements = driver.findElements(By.xpath("//button"));
	//	List<WebElement> elements = driver.findElements(By.tagName("h2")); 
		
		/*for (int i=0; i<title.size(); i++)
		{
			System.out.println(title.get(i).getText());
		}*/
		for (WebElement element: elements)
		{
			System.out.println(element.getText());
		}
		
		System.out.println("Chay hoan tat!!!");
		TearDowwn();

	}

}
