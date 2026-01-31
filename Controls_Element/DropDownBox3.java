package Controls_Element;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import Intialization.init;

public class DropDownBox3 extends init{

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		/*
		 * Chọn ô Select a country
		 * Nhập tên đất nước cần tìm trong ô text Select a Country
		 * Nhấn Enter để tìm kiếm theo tên
		 */
		Setup();
		driver.navigate().to("https://techydevs.com/demos/themes/html/listhub-demo/listhub/index.html");
		Thread.sleep(3000);
		//Lay Xpath cua nut mui ten
		WebElement Selectcountry = driver.findElement(By.xpath("//span[contains(text(),'Select a Country')]"));
		Selectcountry.click();
		//Lay Xpath cua noi dung Select o Country
		//WebElement Selectcountry = driver.findElement(By.xpath("//span[normalize-space()='Select a Country']"));
		
		//Chon 1 option bang cach go tu khoa vao o text
		WebElement InputSelectcountry = driver.findElement(By.xpath("//body/section[1]/div[3]/div[1]/div[1]/div[2]/div[2]/div[1]/div[1]/div[1]/input[1]"));
		InputSelectcountry.sendKeys("VietNam");
		
		//Xu ly nhan Enter khi da nhap "VietNam" vao o text
		//Dung thu vien Action de xu ly su kien ban phim
		Thread.sleep(3000);
		Actions action = new Actions(driver);
		//Ham build de xay dung hanh dong cho action, ham perform de xac nhan viec xay dung do
		action.sendKeys(Keys.ENTER).build().perform();
		
		System.out.println("Da chay xong");
		//TearDowwn();
	}

}
