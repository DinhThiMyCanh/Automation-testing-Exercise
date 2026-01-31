package Wait;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import Intialization.init;

public class ExplicityWait_2 extends init{

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		Setup();
		//To create a new instance of Firefox Driver
		driver.get("https://www.selenium.dev/selenium/web/dynamic.html");
	    WebElement revealed = driver.findElement(By.id("revealed"));
	    driver.findElement(By.id("reveal")).click();

	    Wait<WebDriver> wait = new WebDriverWait(driver, Duration.ofSeconds(2));
	    wait.until(d -> revealed.isDisplayed());
	    
	    revealed.sendKeys("Displayed");
	    TearDowwn();

	}

}
