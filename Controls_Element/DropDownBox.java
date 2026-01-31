package Controls_Element;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import Intialization.init;

public class DropDownBox extends init {
	public static void main(String[] args) throws Exception {
		/*
		 * we would access the dropdown below the text Select One, select the value Dr.
		 * https://www.tutorialspoint.com/selenium/selenium_drop_down.htm
		 */
		Setup();
		// Opening the webpage where we will get dropdown
	      driver.get("https://www.tutorialspoint.com/selenium/practice/select-menu.php");

	      // identify dropdown then select its options by value
	      WebElement dropdown = driver.findElement(By.xpath("//*[@id='inputGroupSelect03']"));
	      Select select = new Select(dropdown);

	      // get option selected by default
	      WebElement o = select.getFirstSelectedOption();
	      System.out.println("Option selected by default: " + o.getText());

	      // select an option by value- để hiển thị trên InputBox
	       select.selectByValue("1");
	     // Hoặc: select.selectByIndex(5);
	    //Hoặc  select.selectByVisibleText("Mr.");
	      
	      
	      // get selected option
	      List<WebElement> selectedOptions = select.getAllSelectedOptions();
	      for (WebElement opt : selectedOptions){
	         System.out.println("Selected Option is: " + opt.getText());
	      }

	      // get all options of dropdown
	      List<WebElement> options =select.getOptions();
	      for (WebElement opt : options){
	         System.out.println("Options are: " + opt.getText());
	      }

	      // check if multiselect dropdown
	      Boolean b = select.isMultiple();
	      System.out.println("Boolean value for checking is: "+ b);
		TearDowwn();
	}

}
