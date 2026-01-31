package JavaScriptExecutor;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import Intialization.init;

public class JavaScriptExecutor1 extends init {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		Setup();
		// Opening the webpage where we will identify edit box to enter
	      driver.get("https://www.tutorialspoint.com/selenium/practice/text-box.php");

	      // Identify the input box with xpath locator
	      WebElement e = driver.findElement(By.xpath("//*[@id='fullname']"));

	      // enter text in input box using JavascriptExecutor
	      JavascriptExecutor javascriptExecutor = (JavascriptExecutor) driver;
	      javascriptExecutor.executeScript("arguments[0].setAttribute('value', 'Selenium Java')", e);

	      // Get the value entered
	      String text = driver.findElement(By.xpath("//*[@id='fullname']")).getAttribute("value");
	      System.out.println("Entered text with JavaScript Executor is: " + text);

	      // clear the text entered
	      e.clear();

	      // Get no text after clearing text
	      String text1 = driver.
	      findElement(By.xpath("//*[@id='fullname']")).getAttribute("value");
	      System.out.println("Get text after clearing: " + text1);
		TearDowwn();

	}

}
