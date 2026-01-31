package BaiKtra;

import org.openqa.selenium.By;

import Intialization.init;

public class Bai_2 extends init {
	public static void main(String[] args) throws Exception {
		Setup();
		//Test chức năng Đăng Ký
		driver.get("https://nhen.vn/");
		driver.findElement(By.xpath("//div[@class='header-wrap container']//img[@alt='icon-account']")).click();
		driver.findElement(By.xpath(" //div[@class='icon-action header-right__icons ']//a[@title='Đăng ký'][contains(text(),'Đăng ký')]")).click();
		
		driver.findElement(By.id("lastName")).sendKeys("Thi My Canh");
		
		driver.findElement(By.id("firstName")).sendKeys("Dinh");
		driver.findElement(By.id("Phone")).sendKeys("0989116767");
		driver.findElement(By.id("email")).sendKeys("canhdhqn@gmail.com");
		driver.findElement(By.id("password")).sendKeys("canh260180cntt");
		driver.findElement(By.xpath("//body/section[1]/div[1]/div[1]/div[2]/div[1]/div[1]/div[1]/form[1]/div[2]/div[3]/button[1]")).click();
		TearDowwn();
		
	}

}
