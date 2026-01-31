package Test_Browers;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Chrome2 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		String url = "https://www.youtube.com/";
		driver.get(url);
		driver.manage().window().maximize();
		
		String expectedTitle = "YouTube";
        // getTitle() hàm lấy title của trang web
		String actualTitle = driver.getTitle();

        // So sánh kết quả thực tế với mong đợi
		if (expectedTitle.equals(actualTitle)) {
			System.out.println("Test Passed!");
		} else {
			System.out.println("Test Failed!");
		}
		Thread.sleep(2000);
		driver.close();

	}

}
