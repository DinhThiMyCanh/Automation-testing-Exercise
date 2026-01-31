package BaiThucHanh_GetProduct;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import Intialization.init;

public class Getproduct_Cach2 extends init {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		Setup();
		driver.get("https://automationexercise.com");
		List<WebElement> products = driver.findElements(By.xpath("//*[@class='productinfo text-center')]"));
		for (WebElement product : products) {
			WebElement e = product.findElement(By.xpath("//p"));
			String content = e.getText();
			System.out.println(content);
			System.out.println("--------------");
			
		}
			
		TearDowwn();


	}

}
