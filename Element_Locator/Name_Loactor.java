package Element_Locator;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Name_Loactor {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		/*
		  TC1: Đăng nhập không thành công
		  - Chuyển đến trang https://demo.guru99.com/v4/
		  - Nhập nội dung rỗng vào UserID
		  - Nhập nội dung Passord "12234"
		  - Click chuột vào Login
		  - Xác minh rằng thông báo "User-ID must not be blank" xuất hiện
		  */
		
		WebDriver driver = new ChromeDriver();
		String url ="https://demo.guru99.com/v4/";
		driver.get(url);
		driver.manage().window().maximize();
		
		//Tìm và Nhập rỗng ID
		WebElement UserID = driver.findElement(By.name("uid"));
		UserID.sendKeys("");
		//Tìm và nhập Password 123
		WebElement Password = driver.findElement(By.name("password"));
		Password.sendKeys("123");
		
		WebElement message1 = driver.findElement(By.id("message23"));
		System.out.print("Thanh cong!!"+message1.getText());
		
		//Tìm và Click vào Login
		WebElement Login = driver.findElement(By.name("btnLogin"));
		Login.click();
		
		
		//Chuyển sang 1 hộp thoại message và nhấp OK
		Alert alert = driver.switchTo().alert();
		alert.accept();
		
		Thread.sleep(2000);
		driver.close();
	}

}
