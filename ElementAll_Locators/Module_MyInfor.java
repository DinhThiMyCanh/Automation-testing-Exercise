package ElementAll_Locators;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import Intialization.init;

public class Module_MyInfor extends init {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		
		/*
		 * Chạy hơi chậm
		 * �?ăng nhập
		 * Ch�?n mục MyInfor
		 * Ch�?n mục Job
		 */
		Setup();
		driver.navigate().to("https://opensource-demo.orangehrmlive.com");
		
			
			//Khai bao doi tuong WebElement
			//Click vao Login
		//	WebElement button_login = driver.findElement(By.id("btn-login"));
			//button_login.click();
			//Khi Locator uu tien theo thu tu id, name, cssSelector
			//Khong nen dung class name vi de bi trung
		
			driver.manage().timeouts().implicitlyWait(3,TimeUnit.SECONDS);	
			//Dung Locator la name vi khong co id
			WebElement input_Username = driver.findElement(By.name("username"));
			input_Username.sendKeys("Admin");
			
			WebElement input_Password = driver.findElement(By.name("password"));
			input_Password.sendKeys("admin123");
			
			//Dung Locator cssSelector vi khong co id, name
			WebElement button_Login = driver.findElement(By.cssSelector("[type='submit']"));
			button_Login.click();
			
			
			//WebElement link_MyInfo = driver.findElement(By.linkText("My Info"));
			//Hoac partialLinkText de lay 1 phan cua Text vi co the Text dai
			WebElement link_MyInfo = driver.findElement(By.partialLinkText("Info"));
			link_MyInfo.click();
			
			
			//Dung Xpath
			driver.findElement(By.xpath("//a[contains(text(),'Job')]")).click();

			TearDowwn();
			
			//Lua chon dung id, name, cssSelector hay Xpath
			//Neu the khong co id, name thi dung xpath, da so dung xpath
			//Neu IP dong thi dung Xpath van chinh xac

	}

}
