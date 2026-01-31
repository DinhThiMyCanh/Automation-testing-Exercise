package Controls_Element;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementNotInteractableException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Wait;

import Intialization.init;

public class DropDownBox4_BPB_Application extends init {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		/*
		 * Load trang
		 * Tìm tất cả manufacturers (nhà sản xuất) trong bảng dropdown
		 * Vói mỗi nhà sản xuất tìm thấy, in tất cả các sản phẩm của nhà sản xuất đó ra màn hình
		 * 
		 */
		Setup();
		driver.get("http://practice.bpbonline.com");
	
		//Tạo phan tu dropdown
		Select manufacturers = new Select(driver.findElement(By.xpath("//select[@name='manufacturers_id']")));
		
		//Lấy tất cả các phần tử
		List<WebElement> allmanfs = manufacturers.getOptions();
		/*for (WebElement manf: allmanfs)
			System.out.println(manf.getText());*/
		
		//Bỏ phần tử Please Select
		allmanfs.remove(0);
		
		//Tạo danh sách để lưu trữ tất cả tên nhà sản xuất
		ArrayList<String> names = new ArrayList<String>();
		for (WebElement manf: allmanfs)
			names.add(manf.getText());
		
		//Chọn từng nhà sản xuất và hiển thị các sản phẩm của họ
		for (String name: names){
			//Rất dẽ xảy ra lỗi thay đổi trạng thái trang web
			try
			{
				//Chọn 1 nhà sản xuất theo tên
				manufacturers.selectByVisibleText(name);
				
				//Xử lý trạng thái trang thay đổi- các sản phẩm load theo nhà sản xuất
				manufacturers = new Select(driver.findElement(By.xpath("//select[@name='manufacturers_id']")));
				
			    // Thực hiện các hành động trên phần tử
				String st ="There are no products available in this category.";
				if (driver.getPageSource().contains(st)) {
					System.out.println("Khong co sp nao");
				} else
				{
				    //create the table element
					WebElement productTable = driver.findElement(By.xpath("//table[@class='productListingData']"));
					
				    //Fetch all table rows
					System.out.println("\n\nThe manufacturer - "+name +" products are listed--");
					List<WebElement> rows = productTable.findElements(By.xpath("//*/tbody/tr"));
					for(WebElement row : rows) {
						//Fetch all table cols
						System.out.println(row.getText());
					}	
				}	
				
				
			} catch (StaleElementReferenceException e) {
				e.toString();
				System.out.println("Lỗi:"+e.getMessage());
			}
			
		}
		
		TearDowwn();

	}

}
