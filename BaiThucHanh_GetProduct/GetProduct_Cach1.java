package BaiThucHanh_GetProduct;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import Intialization.init;

public class GetProduct_Cach1 extends init{

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		/*
		 * Lấy thông tin toàn bộ sp. Các sp ở đây được tổ chức bằng thẻ div, không phải table
		 * Cách lấy:
		 * - Lấy Xpath của sp thứ 1://body/section[2]/div[1]/div[1]/div[2]/div[1]/div[2]
		 * -Lấy Xpath của sp thứ 2://body/section[2]/div[1]/div[1]/div[2]/div[1]/div[3]
		 * - Sau đó tìm ra Xpath cho tất cả sp = các b�? []ở thẻ div cuối cùng
		 */
		Setup();
		driver.get("https://automationexercise.com");
		List<WebElement> es = driver.findElements(By.xpath("//body/section[2]/div[1]/div[1]/div[2]/div[1]/div"));
		for (WebElement e : es) {
			String content = e.getText();
			//System.out.println(content);
			//Tách lấy tên sp
			if (content!="") {
				String [] st =  content.split("\n");
				System.out.println(st[1]);
			}
			System.out.println("--------------"+content.length());
			
		}
			
		TearDowwn();

	}

}
