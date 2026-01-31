package Controls_Element;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import Intialization.init;

public class CheckBox1 extends init {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		/*
		 * Select Checkbox and Verify
		 * https://www.tutorialspoint.com/selenium/selenium_webdriver_handling_checkboxes.htm
		 */
		
		Setup();
		  // Opening the webpage where we will identify checkbox
	      driver.get("https://www.tutorialspoint.com/selenium/practice/selenium_automation_practice.php");

	      // identify the first checkbox
	      WebElement checkBox = driver.findElement(By.xpath("//*[@id='hobbies']"));

	      // click the checkbox
	      checkBox.click();

	      // check if a checkbox is selected
	      boolean result = checkBox.isSelected();
	      System.out.println("Checking if a checkbox is selected: " + result);
		
	      TearDowwn();

	}

}
