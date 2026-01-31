package BaiKtra;

import org.openqa.selenium.By;

import Intialization.init;

public class Bai1 extends init{

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		Setup();
		driver.get("https://magento.softwaretestingboard.com/");
		driver.findElement(By.linkText("Men")).click();
		driver.findElement(By.linkText("Tops")).click();
		//driver.findElement(By.xpath("//a[@id='ui-id-19']")).click();
		
		driver.findElement(By.xpath("//div[contains(text(),'Size')]")).click();
		driver.findElement(By.xpath("//a[@aria-label='XL']//div[contains(@class,'swatch-option text')][normalize-space()='XL']")).click();
		driver.findElement(By.xpath("//li[1]//div[1]//div[1]//div[3]//div[1]//div[1]//form[1]//button[1]//span[1]")).click();
		
		System.out.println("Chay thanh cong!");
		
		TearDowwn();
	}

}
