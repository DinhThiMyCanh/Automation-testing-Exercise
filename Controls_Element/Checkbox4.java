package Controls_Element;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import Intialization.init;

public class Checkbox4 extends init {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		Setup();
		driver.get("https://the-internet.herokuapp.com/checkboxes");
		
		WebElement firstCheckbox=driver.findElement(By.xpath("//input[1]"));
		System.out.println(firstCheckbox.isDisplayed());
		System.out.println(firstCheckbox.isEnabled());
		System.out.println(firstCheckbox.isSelected());
		firstCheckbox.click();
		System.out.println(firstCheckbox.isSelected());
		TearDowwn();

	}

}
