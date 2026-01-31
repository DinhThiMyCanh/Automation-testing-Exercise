package Controls_Element;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import Intialization.init;

public class DateTimePicker extends init{

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		/*Past Date Selection: chọn ngày/tháng/năm và giờ, phút
		 * https://www.tutorialspoint.com/selenium/selenium_webdriver_date_time_picker.htm
		 */
		Setup();
		 // URL launch for accessing calendar
	      driver.get("https://www.tutorialspoint.com/selenium/practice/date-picker.php");
	      
	      // identify element to get calendar
	      WebElement f = driver.findElement(By.xpath("//*[@id='datetimepicker2']"));
	      f.click();
	      
	      // selecting month June
	    
	     // WebElement month = driver.findElement(By.xpath("/html/body/div[3]/div[1]/div/div/select"));
	     //Hoặc
	      WebElement month = driver.findElement(By.xpath("//body/div[3]/div[1]/div[1]/div[1]/select[1]"));
	      Select select = new Select(month);
	      select.selectByVisibleText("June");
	      
	      // getting selected month
	      String selectedMonth = select.getFirstSelectedOption().getText();
	      System.out.println(selectedMonth);
	      
	      // selecting year 2023
	     // WebElement year = driver.findElement(By.xpath("/html/body/div[3]/div[1]/div/div/div/input"));
	      WebElement year = driver.findElement(By.xpath("//body/div[3]/div[1]/div[1]/div[1]/div[1]/input[1]"));
	      
	      // removing existing year then entering
	      year.clear();
	      year.sendKeys("2023");
	      
	      // selecting day 4
	      WebElement day = driver.findElement(By.xpath("//span[contains(@aria-label,'"+selectedMonth+" 4')]"));
	      day.click();
	      
	      // selecting AM time
	      WebElement time = driver.findElement(By.xpath("/html/body/div[3]/div[3]/span[2]"));
	      if (time.getText().equalsIgnoreCase("PM")){
	         time.click();
	      }
	      
	      // selecting hour
	      WebElement hour = driver
	         .findElement(By.xpath("/html/body/div[3]/div[3]/div[1]/input"));
	      
	      // removing existing hour then entering
	      hour.clear();
	      hour.sendKeys("9");
	      
	      // selecting minutes
	      WebElement minutes = driver.findElement(By.xpath("/html/body/div[3]/div[3]/div[2]/input"));
	      
	      // removing existing minutes then entering
	      minutes.clear();
	      minutes.sendKeys("5");
	      
	      // reflecting both date and time
	      f.click();
	      
	      // get date and time selected
	      String v = f.getAttribute("value");
	      System.out.println("Date and time selected by Date Time Picker: " + v);
	      
	      // check date and time selected
	      if (v.equalsIgnoreCase("2023-06-04 09:05")){
	         System.out.print("Date and Time selected successfully");
	      } else {
	         System.out.print("Date and Time selected unsuccessfully");
	      }
	      
	      TearDowwn();

	}

}
