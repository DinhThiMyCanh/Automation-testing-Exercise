package ExampleScreenShot;


import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;

import org.apache.commons.io.FileUtils;
//import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import Intialization.init;

public class Example_oscommerce extends init {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		/*
		 *- Open the application.
			-Click My Account link.
			-Type username, using the data read from CSV file.
			-Type password, using the data read from the CSV file.
			-Click Sign In.
			-If the user logs in successfully, capture the screenshot and then
			-click on log off and continue the link.
			-If the user does not log in successfully, then capture the
			-screenshot and close the application.
			
			Lưu ý: Username: bpb@bpb.com và password: bpb@123 không đăng nhập được
		 */
		//Đọc nội dung từ file CSV
		FileReader readerObj = new FileReader("DataFiles\\login.csv");
		BufferedReader reader = new BufferedReader(readerObj);
		//Đọc từng dòng
		String line = reader.readLine();
		
		Setup();
		driver.get("http://practice.bpbonline.com");
		while (line!=null) {
			//Tách Username và password
			String [] st = line.split(",");
			
			driver.findElement(By.linkText("My Account")).click();
			driver.findElement(By.name("email_address")).sendKeys(st[0]);
			driver.findElement(By.name("password")).sendKeys(st[1]);
			
			//driver.findElement(By.id("tdb5")).click(); Không tìm được theo id này
			
			//Tìm và click Sign in
			driver.findElement(By.xpath("//*[@id='tdb5']")).click();
			
			if (driver.getPageSource().contains("My Account Information")) {
				//Chụp lại màn hình
				File screen =((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
				//Chuyển đổi sang file .jpg và lưu vào thư mục ScreenShots
				String frame = "ScreenShots\\" +st[0] +".jpg"; //Tên file là Username
				//Phải import thư viện từ classPath
				FileUtils.copyFile(screen, new File(frame));
				
				driver.findElement(By.linkText("Log Off"));
				driver.findElement(By.id("tdb4")).click();//nút Continue
			} else {
				//Chụp lại màn hình
				File screen =((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
				//Chuyển đổi sang file .jpg và lưu vào thư mục ScreenShots
				String frame = "ScreenShots\\" +st[0] +".jpg"; //Tên file là Username
				//Phải import thư viện từ classPath
				FileUtils.copyFile(screen, new File(frame));
			}
			line = reader.readLine();	
		}
		TearDowwn();

	}

}
