package Demo_TestNG;

import org.testng.annotations.Test;

import com.beust.jcommander.Parameter;

import Initialization.Init;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.openqa.selenium.By;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;

public class TestFunctionLogin extends Init{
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
  @Parameters({"browser"})
  public void beforeMethod(String brow) {
	  SetUp(brow);
  }

  @AfterMethod
  public void afterMethod() throws InterruptedException {
	  Teardown();
  }

}
