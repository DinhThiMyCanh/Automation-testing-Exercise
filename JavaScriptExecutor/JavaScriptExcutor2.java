package JavaScriptExecutor;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaScriptExcutor2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// TODO Auto-generated method stub
				/*
				 * Element bị che khuất bởi 1 phần tử khác
				 * Giải pháp: Sử dụng javaScriptExecutor
				 */
				WebDriver driver = new ChromeDriver();
				driver.get("https://www.techlistic.com/p/selenium-practice-form.html");
				
				driver.manage().window().maximize();
				//Bị che khuất bởi 1 phần tử khác nên không click được
				/*try {
					WebElement element = driver.findElement(By.id("profession-1"));
					element.click();
					if (element.isSelected())
						System.out.print("OK");
					else
						System.out.print("No");
				}catch (Exception e) {
					System.out.print(e.getMessage());
					
				}*/
				//Khắc phục phần tử bị che khuất
				JavascriptExecutor js = (JavascriptExecutor) driver;
				//Cuộn trang khoảng 500px
				js.executeScript("window.scrollBy(0,1200)");
				//Click vào checkBox Automation tester
				js.executeScript("document.getElementById('profession-1').click()");
				
				//Thread.sleep(2000);
				//driver.close();
	}

}
