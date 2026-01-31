package Element_Locator;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class ID_Loactor {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		String url ="https://qnu.edu.vn/login.aspx";
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(3,TimeUnit.SECONDS);
		
	/*	WebElement Ten_Dang_Nhap = driver.findElement(By.id("Login1_UserName"));
		Ten_Dang_Nhap.sendKeys("Cong nghe thong tin");*/
	//Hoặc
		driver.findElement(By.id("Login1_UserName")).sendKeys("Cong nghe thong tin");
		
		WebElement Mat_Khau = driver.findElement(By.id("Login1_Password"));
		Mat_Khau.sendKeys("12345canh");
		
		WebElement Dang_Nhap = driver.findElement(By.id("Login1_LoginButton"));
		if(Dang_Nhap != null) {
		    System.out.println("Element found by ID");
		}
		
		if (driver.getPageSource().contains("TRƯỜNG ĐẠI HỌC QUY NHƠN"))
		{
			
		}
		System.out.print("Chay thanh cong!!!");
		Thread.sleep(2000);
		driver.close();		

	}

}
