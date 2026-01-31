package Wait;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import Intialization.init;

public class ExplicitlyWait extends init {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		//Initialize driver object
			Setup();
				
			 // Mở website
	        driver.get("http://practice.bpbonline.com/");
	        
	        // Login
	        driver.findElement(By.linkText("My Account")).click();
	        driver.findElement(By.name("email_address")).sendKeys("bpb@bpb.com");
	        driver.findElement(By.name("password")).sendKeys("bpb@123");

	        // Tìm và click Sign in (nên dùng By.id thay vì xpath)
	        driver.findElement(By.id("tdb5")).click();

	        // Explicit Wait để đợi nút Log Off xuất hiện, 
	        //Chờ nút "Log Off" hiển thị để đọc text, không bị enable, Không bị che khuất
	        //visibilityOfElementLocated → chỉ cần nhìn thấy được
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        WebElement log_off = wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("Log Off")));
	        
	        // Logout
	        log_off.click();

	        // Đợi Continue button xuất hiện rồi click
	        //Chờ nút "Continue" sẵn sàng click, xử lý khi bị che khuất hoặc enable
	        //elementToBeClickable → vừa nhìn thấy, vừa có thể click an toàn
	        WebElement btnContinue = wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Continue")));
	        btnContinue.click();

	        System.out.println("Chạy thành công!");

	        TearDowwn();
					
				
				
	}

}
