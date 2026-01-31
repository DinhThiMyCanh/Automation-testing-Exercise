package Action;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import Intialization.init;

public class Action3 extends init {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		/*
		 * Thực hiện kéo đối tượng "Drag me to my target" thả sang "Drop here"
		 * - Chuyển đến trang: https://jqueryui.com/droppable/.
		 * - Cuộn trang xuống dùng JavascriptExecutor
		 * - Chuyển đến iFrame có chứa đối tượng
		 * - Thực hiện kéo và thả
		 * - Đóng ứng dụng
		 */
		Setup();
			driver.get("https://jqueryui.com/droppable");
			
			//Thực hiện cuộn trang web bằng JavascriptExecutor bằng Selenium
			JavascriptExecutor js = (JavascriptExecutor) driver;
			//Cuộn trang theo chiều dọc cho đến hết (cuối trang)
		//	js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
			//Cuộn trang khoảng 200px
			js.executeScript("window.scrollBy(0,200)");
			
			//Chuyển đến iFrame
			driver.switchTo().frame(driver.findElement(By.className("demo-frame")));
			
			//Chọn Element nguồn
			WebElement drap = driver.findElement(By.id("draggable"));
			//Chọn Element đích
			WebElement drop = driver.findElement(By.id("droppable"));
			
			//Tạo action trên đối tượng
			Actions act = new Actions(driver);
			act.dragAndDrop(drap, drop).perform();
			
			System.out.print("Chạy thành công");
			
		//TearDowwn();
	}

}
