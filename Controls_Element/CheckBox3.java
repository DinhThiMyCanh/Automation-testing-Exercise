package Controls_Element;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import Intialization.init;

public class CheckBox3 extends init {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		/*
		 * Validate Checkboxes
		 */
		Setup();
		 // Opening the webpage where we will identify checkbox
	      driver.get("https://www.tutorialspoint.com/selenium/practice/selenium_automation_practice.php");

	      // identify checkbox but not select. Lấy Xpath từ ngoài vào trong
	      WebElement checkBox = driver.findElement(By.xpath("//*[@id='practiceForm']/div[7]/div/div/div[2]/input"));

	      //Lấy nhãn checkbox Reading
	      WebElement checkBox_Lable = driver.findElement(By.xpath("//*[@id='practiceForm']/div[7]/div/div/div[2]/label"));
	      System.out.println(checkBox_Lable.getText());
	      
	      // verify if checkbox is selected
	      boolean result = checkBox.isSelected();
	      System.out.println("Checking if a checkbox is selected: " + result);

	      // verify if checkbox is displayed
	      boolean result1 = checkBox.isDisplayed();
	      System.out.println("Checking if a checkbox is displayed: " + result1);
	      
	      // verify if checkbox is enabled
	      boolean result2 = checkBox.isEnabled();
	      System.out.println("Checking if a checkbox is enabled: " + result2);
		TearDowwn();
	}

}
