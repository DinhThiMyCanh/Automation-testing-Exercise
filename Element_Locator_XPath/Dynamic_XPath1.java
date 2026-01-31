package Element_Locator_XPath;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import Intialization.init;

public class Dynamic_XPath1 extends init {

	public static void main(String[] args) throws Exception{
		// TODO Auto-generated method stub
		/*
		 * Xpath của id động của 2 nút Female và male
		 */
		Setup();
		String url = "https://www.facebook.com/r.php?locale=en_US";
		driver.get(url);
		//Khong dung nhan label được vì ô rdNu là input trong ô Label
		//WebElement rdNu = driver.findElement(By.xpath("//label[normalize-space()='Female']"));
		
		//Phải thực hiện theo thẻ input
		WebElement rdNu = driver.findElement(By.xpath("//input[@name='sex' and @value='1']"));
		System.out.println(rdNu.isSelected());
		rdNu.click();
		
		if (rdNu.isSelected())
			System.out.println("is female");
		else
			System.out.println("not is female");
		
		TearDowwn();

	}

}
