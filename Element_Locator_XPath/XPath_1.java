package Element_Locator_XPath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XPath_1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/*
		 * Tìm kiếm nhạc trên YouTube
		 */
		WebDriver driver = new ChromeDriver();
		String url = "https://www.youtube.com/";
		driver.get(url);
		driver.manage().window().maximize();

		// Tìm phần tử ô textbox
		WebElement textbox = driver.findElement(By.xpath("//input[@id='search']"));
		// Truyền giá trị cần tìm vào ô textbox
		textbox.sendKeys("How far I'll go");
		
		//Tìm và click vào button Tìm kiếm
	//	WebElement buttonSearch = driver.findElement(By.xpath("//button[@id='search-icon-legacy']"));
		WebElement buttonSearch = driver.findElement(By.xpath("//ytd-masthead/div[@id='container']/div[@id='center']/ytd-searchbox[@id='search']/button[@id='search-icon-legacy']/yt-icon[1]/span[1]/div[1]"));
		buttonSearch.click();
		//driver.close();

	}

}
