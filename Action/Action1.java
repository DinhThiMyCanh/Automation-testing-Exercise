package Action;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import Intialization.init;

public class Action1 extends init{

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		/*
		 * Input Text with Actions Class
		 * https://www.tutorialspoint.com/selenium/selenium_webdriver_input_boxes.htm
		 */
		Setup();
		 // Opening the webpage where we will identify edit box to enter        driver.get("https://www.tutorialspoint.com/selenium/practice/text-box.php");
		  driver.get("https://www.tutorialspoint.com/selenium/practice/text-box.php");
	      // Identify the input box with xpath locator
	      WebElement e = driver.findElement(By.xpath("//*[@id='fullname']"));

	      // enter text in input box using Actions class
	      Actions action = new Actions(driver);
	      action.sendKeys(e, "SeleniumS").perform();

	      // Get the value entered
	      String text = driver.
	      findElement(By.xpath("//*[@id='fullname']")).getAttribute("value");
	      System.out.println("Entered text with Actions class is: " + text);

	      // clear the text entered
	      e.clear();

	      // Get no text after clearing text
	      String text1 = driver.
	      findElement(By.xpath("//*[@id='fullname']")).getAttribute("value");
	      System.out.println("Get text after clearing: " + text1);
	     
	      TearDowwn();
	}

}
