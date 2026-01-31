package Element_Loactor_tutorialspoint;

import org.openqa.selenium.By;

import Intialization.init;

public class CSS_Locator2 extends init {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		Setup();
		driver.get("https://login.wordpress.org/");
		try {
			
			
			//Tìm checkbox bằng CSS Selector_Không chạy được_chưa hiểu lý do
			driver.findElement(By.cssSelector("//*[id='rememberme']")).click();
			
			//Chạy được nếu dùng Xpath
			//driver.findElement(By.xpath("//*[@id='rememberme']")).click();
		} catch (Exception e) {
			// TODO: handle exception
			System.out.println("Chao");
			e.getStackTrace();
		}
		
		TearDowwn();

	}

}
