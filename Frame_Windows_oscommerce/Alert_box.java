package Frame_Windows_oscommerce;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import Intialization.init;

public class Alert_box extends init{

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		Setup();
		//open chrome browser with the url.
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		driver.findElement(By.xpath("//button[normalize-space()='Click for JS Alert']")).click();
		Thread.sleep(2000); //wait for alert to appear
		
		Alert alertBox= driver.switchTo().alert(); //accept the alert
		alertBox.accept(); //Tức là nhấp nút ok
	//	if(driver.findElement(By.xpath("//p[@id='result']")).getText().contains("You successfully clicked an alert")){
		//Hoặc
		if (driver.getPageSource().contains("You successfully clicked an alert")) {
			System.out.println("Alert was handled");
		}else {
			System.out.println("Alert was not handled");
			
		}
		TearDowwn();

	}

}
