package BaiKtra;

import org.openqa.selenium.By;

import Intialization.init;

public class Bai3 extends init{

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		Setup();
		driver.get("https://www.demoblaze.com/");
		driver.findElement(By.xpath("//a[@id='login2']")).click();
		driver.findElement(By.id("loginusername")).sendKeys("dinhthimycanh");
		driver.findElement(By.id("loginpassword")).sendKeys("123456");
		driver.findElement(By.xpath("//button[contains(text(),'Log in')]")).click();
		
		//TearDowwn();

	}

}
