package Test_Browers;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Microsoft_Edge {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new EdgeDriver();
		String url ="https://www.selenium.dev/downloads/";
		driver.navigate().to(url);
		
		System.out.print("Chay thanh cong!!!");
		Thread.sleep(2000);
		driver.close();
	}

}
