package Demo_TestNG;

import org.testng.annotations.Test;

import Initialization.Init;

import org.testng.annotations.BeforeMethod;

import java.io.*;

import org.openqa.selenium.By;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;

public class Demo_DataProvider extends Init {
  @Test(dataProvider = "dp")
  public void validLogin(String User, String pwd) {
	  driver.get("http://practice.bpbonline.com/");
		
		//Tìm và click My Account
		driver.findElement(By.linkText("My Account")).click();
		
		//Tìm và nhập Email, password
		driver.findElement(By.name("email_address")).sendKeys(User);
		driver.findElement(By.name("password")).sendKeys(pwd);
		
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


  @DataProvider
  public Object[][] dp() {
    String [][] data = new String[2][2];
    //Đọc dữ liệu từ file
    int i=0;
    try {
    	FileReader readerObj = new FileReader("DataFiles\\login.csv");
		BufferedReader reader = new BufferedReader(readerObj);
		//Đọc từng dòng
		String line = reader.readLine();
		while (line!=null) {
			//Tách Username và password
			String [] st = line.split(",");
			data[i][0] = st[0];//User name
			data[i][1] = st[1];//password
			
			line = reader.readLine();
			i++;
		}
			
    }catch (IOException e) {
		// TODO: handle exception
    	e.printStackTrace();
	}
		
    
    
    
    return data;
  }
}
