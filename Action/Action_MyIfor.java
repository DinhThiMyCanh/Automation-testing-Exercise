package Action;


import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Intialization.init;
public class Action_MyIfor extends init {
	public static void main(String[] args) throws Exception {
			Setup();
		        driver.navigate().to("https://opensource-demo.orangehrmlive.com");

		        // Login
		        driver.findElement(By.name("username")).sendKeys("Admin");
		        driver.findElement(By.name("password")).sendKeys("admin123");
		        driver.findElement(By.cssSelector("[type='submit']")).click();

		        try {
		            // Click My Info
		            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		            wait.until(ExpectedConditions.elementToBeClickable(By.linkText("My Info"))).click();

		            // Wait cho First Name xuất hiện
		            WebElement fName = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@placeholder='First Name']")));

		            // Xóa nội dung và nhập mới
		      /*    fName.sendKeys(Keys.CONTROL + "a"); //Tuong tu Ctrl+A chọn tất cả
		            fName.sendKeys(Keys.DELETE);
		            fName.sendKeys("My Canh");*/
		            
		     	
		           Actions action = new Actions(driver);
		                  action.moveToElement(fName)
		                  .doubleClick()
		                  .sendKeys(Keys.DELETE)
		                  .sendKeys("My Canh")
		                  .build()
		                  .perform();

		            // In ra giá trị mới
		            System.out.println("Chào bạn: " + fName.getAttribute("value"));
		        } catch (Exception e) {
		            System.out.println("❌ Lỗi: " + e.getMessage());
		        } finally {
		            TearDowwn();
		        }
		    }

	



}
