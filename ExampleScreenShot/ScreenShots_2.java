package ExampleScreenShot;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScreenShots_2 {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		 WebDriver driver = new ChromeDriver();
		    driver.get("https://www.example.com");
		    WebElement element = driver.findElement(By.cssSelector("h1"));
		    File scrFile = element.getScreenshotAs(OutputType.FILE);
		    FileUtils.copyFile(scrFile, new File("./image.png"));
		    driver.quit();

	}

}
