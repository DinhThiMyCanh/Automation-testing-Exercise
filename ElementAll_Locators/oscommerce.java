package ElementAll_Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import Intialization.init;

public class oscommerce extends init {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		/*Trang 80
		 * B1: Mở http://practice.bpbonline.com/index.php
		 * B2: Click on the My Account
		 * B3: Sign In successfully
		 * B4: After signing in, you reach the My Account Information page. View or change my account
information. Change Profile 
		 * B5:We can edit any information in the profile section; let us say we want to
modify the Telephone Number and Gender
		* B6:click on the Log Off link and continue to log off from the
account, and go back to the home page:

		 */
		Setup();
		driver.get("http://practice.bpbonline.com/");
		
		//Tìm và click My Account
		driver.findElement(By.linkText("My Account")).click();
		
		//Tìm và nhập Email, password
		driver.findElement(By.name("email_address")).sendKeys("bpb@bpb.com");
		driver.findElement(By.name("password")).sendKeys("pbp@123");
		
		//Tìm và click Sign in
		driver.findElement(By.xpath("//*[@id='tdb5']")).click();
		
		//Thay đổi Profile
		driver.findElement(By.partialLinkText("my account information.")).click();
		
		//Thay đổi giới tính
		try
		{
			WebElement nam = driver.findElement(By.xpath("//tbody/tr[1]/td[2]/input[1]"));
			WebElement nu = driver.findElement(By.xpath("//tbody/tr[1]/td[2]/input[2]"));
			if (nam.isSelected())
			{
				nu.click();
			}else
			{
				nam.click();
			}
		}catch (Exception e) {
			// TODO: handle exception
			System.out.print("Lỗi");
			e.printStackTrace();
		}
		
		//Thay đổi Telephone
		WebElement phone = driver.findElement(By.name("telephone"));
		phone.clear();
		phone.sendKeys("098533333");
		
		//Click Continue
		driver.findElement(By.id("tdb5")).click();
		
		if (driver.getPageSource().contains("Your account has been successfully updated."))
		{
			System.out.println("Thay đổi Profile thành công");
		}else
		{
			System.out.println("Thay đổi Profile không thành công");
		}
		driver.findElement(By.linkText("Log Off"));
		driver.findElement(By.id("tdb4")).click();
		
		TearDowwn();

	}

}
