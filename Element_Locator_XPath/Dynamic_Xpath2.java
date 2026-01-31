package Element_Locator_XPath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import Intialization.init;

public class Dynamic_Xpath2 extends init{

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
/*
 * https://www.facebook.com/. Nút Login cũng là id động
 * Hướng dẫn: https://www.youtube.com/watch?v=H1_rmdsZ4gI
 */
		Setup();
		driver.get("https://www.facebook.com/");
		
		try {
			driver.findElement(By.xpath("//*[@id='email']")).sendKeys("abcdef");
			driver.findElement(By.xpath("//*[@id='pass']")).sendKeys("12345");
			
			//Tìm id động của nút Login
		//		WebElement btn_login = driver.findElement(By.xpath("//*[starts-with(@id,'u_0')]"));
				
			//Hoặc
		//	WebElement btn_login = driver.findElement(By.xpath("//*[contains(text(),'Log in')]"));
			
			WebElement btn_login = driver.findElement(By.xpath("//*[contains(@id,'u_0_')]"));
			btn_login.click();
			
			System.out.print("Chạy thành công");
		} catch (Exception e) {
			System.out.print(e.getMessage());
			//e.printStackTrace();
			
		}finally {
			TearDowwn();
		}
		
			
	}

}
