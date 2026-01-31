package Test_Browers;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Chrome {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
	//Cách 1:
		String url ="https://www.selenium.dev/downloads/";
		//driver.get(url);
		//Cách 2:
		driver.navigate().to(url);
		driver.manage().window().maximize();//Phóng lớn cửa sổ Window
		
		String title = driver.getTitle(); //actual-kết quả thực tế
	/*	if (title.equals("Downloads | Selenium"))
			System.out.println("Pass");
		else
			System.out.println("Fail");*/
		
		//Sau khi cài đặt TestNG ta dùng assert
		assertEquals(title, "Downloads | Selenium");
			
		System.out.print("Chay Chrome thanh cong!!!");
		Thread.sleep(2000);
		//driver.close();//chạy xong đóng 1 trình duyệt hiện hành
		driver.quit();//chạy xong đóng tất cả các trình duyệt mà Selenium đang làm việc
	}

}
