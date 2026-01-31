package BaiKtra;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import Intialization.init;

public class Bai_2_cau2a extends init {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		Setup();
		driver.get("https://nhen.vn/");
		driver.findElement(By.xpath("//div[@class='header-wrap container']//img[@alt='icon-search']")).click();
		
		driver.findElement(By.xpath(" //input[@placeholder='Tìm theo tên sản']")).sendKeys("Áo thun");
		driver.findElement(By.xpath("//a[contains(text(),'Xem thêm kết quả có chứa')]")).click();
		
		System.out.print("Chay thanh cong");
		TearDowwn();

	}

}
