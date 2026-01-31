package BaiTH3_1;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Bai1 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		// TODO Auto-generated method stub
				/*
				 * Element bị che khuất bởi 1 phần tử khác
				 * Giải pháp: Sử dụng javaScriptExecutor
				 */
				WebDriver driver = new ChromeDriver();
				driver.get("https://www.techlistic.com/p/selenium-practice-form.html");
				
				driver.manage().window().maximize();
				try {
				/*	WebElement element = driver.findElement(By.id("profession-1"));
					element.click();*/
				
					//Khắc phục phần tử bị che khuất
					JavascriptExecutor js = (JavascriptExecutor) driver;
					//Cuộn trang khoảng 500px
					js.executeScript("window.scrollBy(0,1200)");//1200px
					
					//Click vào checkBox Automation tester
					js.executeScript("document.getElementById('profession-1').click()");
				}
				catch (Exception e) {
					System.out.print(e.getMessage());
				}
				
				//Thread.sleep(2000);
			//	driver.close();

	}

}
