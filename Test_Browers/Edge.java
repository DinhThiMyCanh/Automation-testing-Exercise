package Test_Browers;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Edge {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		/*
		 * Xác thực chuyển Từ trang này chuyển sang trang khác
		 */
		WebDriver driver = new EdgeDriver();
		
		String url1 ="http://practice.bpbonline.com/";
		String url2 ="https://www.selenium.dev/";
		
		driver.get(url1);
		System.out.print(driver.getTitle());
		if (driver.getPageSource().contains("Welcome to BPB Online"))
		{
			System.out.println(" Load thanh cong");
		}
		driver.manage().window().maximize();
		
		driver.navigate().to(url2);
		System.out.print(driver.getTitle() );
		if (driver.getCurrentUrl().contains("selenium"))
		{
			System.out.println(" load thanh cong");
		}
		driver.manage().window().maximize();
		
		Thread.sleep(2000);
		driver.close();

	}

}
