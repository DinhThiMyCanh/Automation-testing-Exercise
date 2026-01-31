package TestNG_Example;

import org.testng.annotations.Test;

import Intialization.init;

import org.testng.annotations.BeforeMethod;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;

public class LoginTest extends init{
	/*
	 * Xác thực login thành công
	 */
  @Test
  public void validLogin() {
	  driver.get("http://practice.bpbonline.com/");
		
	//Tìm và click My Account
	driver.findElement(By.linkText("My Account")).click();
	
	//Tìm và nhập Email, password
	driver.findElement(By.name("email_address")).sendKeys("bpb@bpb.com");
	driver.findElement(By.name("password")).sendKeys("bpb@123");
	
	//Tìm và click Sign in
	driver.findElement(By.xpath("//*[@id='tdb5']")).click();
	 if (driver.getPageSource().contains("My Account Information")) {
		 driver.findElement(By.linkText("Log Off")).click();
		 driver.findElement(By.linkText("Continue")).click();
		 Reporter.log("Dang nhap thanh cong");
	 } else {
		 Reporter.log("Dang nhap that bai");
	 } 
  }
  @BeforeMethod
  public void setupBrowser() {
	Setup();
  }

  @AfterMethod
  public void cleanUp() throws Exception {
		TearDowwn();
  }

}
