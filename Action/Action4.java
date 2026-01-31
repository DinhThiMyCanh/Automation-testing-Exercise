package Action;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import Intialization.init;

public class Action4 extends init{

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
	
		Setup();
		driver.navigate().to("https://opensource-demo.orangehrmlive.com");
		
		//Login 
		driver.findElement(By.name("username")).sendKeys("Admin");
	    driver.findElement(By.name("password")).sendKeys("admin123");
		driver.findElement(By.cssSelector("[type='submit']")).click();
		
		try {
			//click My info
			driver.findElement(By.linkText("My Info")).click();
			
			//Xóa và nhập nội dung mới cho trường first name
			//WebElement fName = driver.findElement(By.xpath("//body/div[@id='app']/div[1]/div[2]/div[2]/div[1]/div[1]/div[1]/div[2]/div[1]/form[1]/div[1]/div[1]/div[1]/div[1]/div[2]/div[1]/div[2]/input[1]"));
			WebElement fName = driver.findElement(By.xpath("//*[@placeholder='First Name']"));
		//	WebElement fName = driver.findElement(By.name("firstName"));
				fName.clear(); //Không thực hiện clear() được nên phải dùng Actions
			fName.sendKeys("My Canh");
			
		/*	Actions action = new Actions(driver);
			
			action.moveToElement(fName)
			.doubleClick()
			.sendKeys(Keys.BACK_SPACE)
			.sendKeys("Trung").build().perform();*/
			
			System.out.print("Chao ban "+fName.getText());
		}catch (Exception e) {
			System.out.println(e.getMessage());
		}
		
		
		
	//	TearDowwn();

	}

}
