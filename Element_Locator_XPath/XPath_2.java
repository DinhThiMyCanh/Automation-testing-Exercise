package Element_Locator_XPath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XPath_2 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		String url = "https://www.facebook.com/r.php?locale=en_US";
		driver.get(url);
		driver.manage().window().maximize();
		
		//Tìm Xpath của Radio giới tính nữ 
		
		//Xpath tương đối 
		//Chạy không được vì id động
		//WebElement rdNu = driver.findElement(By.xpath("//input[@id='u_0_4_sc']"));
		//Hoặc thay tag input = '*'
	//	WebElement rdNu = driver.findElement(By.xpath("//*[@id='u_0_4_sc']"));
		//rdNu.click();
		
		//Xpath tương đối tuyệt đối Chạy được
	//	WebElement rdNu = driver.findElement(By.xpath("/html[1]/body[1]/div[1]/div[1]/div[1]/div[2]/div[1]/div[2]/div[1]/div[1]/div[1]/form[1]/div[1]/div[7]/span[1]/span[1]/input[1]"));
	//	rdNu.click();
		WebElement rdNu = driver.findElement(By.xpath("//*[@type='radio' and @value='1']"));
		rdNu.click();
	//	WebElement rdNu = driver.findElement(By.xpath("//*[@type='radio' and @name='sex' and @value='1']"));
	//	rdNu.click();
		
		if (rdNu.isSelected())
			System.out.println("is female");
		else
			System.out.println("not is female");
		
		Thread.sleep(2000);
		driver.quit();
		//Lưu ý: nên sử dụng Xpath tương đối hơn tuyệt đối vì khi HTML thay đổi Xpath tuyệt đối sẽ bị ảnh hưởng
		//Ví dụ: Thẻ div trước span bị thay đỏi
	}

}
