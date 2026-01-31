package Controls_Element;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import Intialization.init;

public class CheckBox2 extends init{

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		/*
		 * Count Total Checkboxes
		 *  https://www.tutorialspoint.com/selenium/practice/selenium_automation_practice.php
		 */
		Setup();
		 // Opening the webpage where we will identify checkbox
	      driver.get("https://www.tutorialspoint.com/selenium/practice/selenium_automation_practice.php");

	      // Retrieve all checkboxes using locator and storing in List
	      List<WebElement> totalChks = driver.findElements(By.xpath("//input[@type='checkbox']"));

	      // count number of checkboxes
	      int count = totalChks.size();
	      System.out.println("Count the checkboxes: " + count);
		TearDowwn();

	}

}
