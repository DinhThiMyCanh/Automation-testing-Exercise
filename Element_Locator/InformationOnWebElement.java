package Element_Locator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import Intialization.init;

public class InformationOnWebElement extends init {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		Setup();
		driver.get("http://practice.bpbonline.com/");
		
		WebElement quickFind=driver.findElement(By.xpath("//input[@title=' Quick Find ']"));
		System.out.println(quickFind.getAttribute("alt"));
		System.out.println(quickFind.getTagName());
		System.out.println(quickFind.getText());
		System.out.println(quickFind.getCssValue("background-color"));
		System.out.println(quickFind.getSize().height);
		System.out.println(quickFind.getRect().height);
		
		TearDowwn();

	}

}
