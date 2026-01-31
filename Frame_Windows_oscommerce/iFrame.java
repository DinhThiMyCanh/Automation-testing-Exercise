package Frame_Windows_oscommerce;

import org.openqa.selenium.By;

import Intialization.init;

public class iFrame extends init {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		/*
		 * iFrame la khung chua text: Your content goes here.
		 */
		Setup();
		//open chrome browser with the url.
				driver.get("https://the-internet.herokuapp.com/iframe");
				//switch the focus to the iframe, we identify in here the iframe using its id property
				driver.switchTo().frame(driver.findElement(By.id("mce_0_ifr")));
				
				//Your content goes here is associated with the paragraph html element
				String contents = driver.findElement(By.xpath("//p")).getText();
				System.out.println(contents);
				
				driver.switchTo().defaultContent(); //switch back to the parent html document
		TearDowwn();

	}

}
