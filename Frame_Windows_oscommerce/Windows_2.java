package Frame_Windows_oscommerce;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Windows_2 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		/*
		 * TC2: �?ăng nhập thành công
		  -Truy cập trang web https://demo.guru99.com/v4/
		  - Nhập nội dung UserID "mngr586309" hợp lệ
		  - Nhập nội dung Passord "yrajuta" hợp lệ
		  - Click chuột vào Login
		  - Xác minh rằng login thành công sẽ Chuyển sang trang: https://demo.guru99.com/v4/manager/Managerhomepage.php
		 */
		
		WebDriver driver = new ChromeDriver();
		String url ="https://demo.guru99.com/v4/";
		driver.get(url);
		driver.manage().window().maximize();
		
		//Tìm và Nhập rỗng ID
		WebElement UserID = driver.findElement(By.name("uid"));
		UserID.sendKeys("mngr586309");
		//Tìm và nhập Password 123
		WebElement Password = driver.findElement(By.name("password"));
		Password.sendKeys("yrajuta");
		//Tìm và Click vào Login
		WebElement Login = driver.findElement(By.name("btnLogin"));
		Login.click();
		
		//Kiểm tra chuyển trang thành công
		Set<String> allWindows = driver.getWindowHandles();
		
		Object [] windows = allWindows.toArray();//chuyển set v�? array để có thể truy cập cửa sổ window
		driver.switchTo().window(windows[0].toString());
		String title ="Welcome To Manager's Page of Guru99 Bank";
		if (driver.getPageSource().contains("title"));
		{
			System.out.println("Login thanh cong va chuyen trang tab window moi");
			
		}
		Thread.sleep(2000);
		driver.close();

	}

}
