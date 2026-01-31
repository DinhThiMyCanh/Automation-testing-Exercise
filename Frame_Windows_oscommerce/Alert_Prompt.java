package Frame_Windows_oscommerce;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;

import Intialization.init;

public class Alert_Prompt extends init{

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		Setup();
		//open chrome browser with the url.
				driver.get("https://the-internet.herokuapp.com/javascript_alerts");
				driver.findElement(By.xpath("//button[normalize-space()='Click for JS Prompt']")).click();
				Thread.sleep(2000); //wait for alert to appear
				
				Alert alertBox= driver.switchTo().alert(); //accept the alert
				String textOnAlert = alertBox.getText(); //fetch the text from alert
				System.out.println(textOnAlert);
				alertBox.sendKeys("Hello how are you"); //sending keys to alert
				
				alertBox.accept();  //Nhap nut ok
				Thread.sleep(2000);
				
				if(driver.findElement(By.xpath("//p[@id='result']")).getText().contains("are you")){
				
					System.out.println("Alert was handled");
				}else {
					System.out.println("Alert was not handled");
					
				}
		TearDowwn();

	}

}
