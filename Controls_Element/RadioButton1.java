package Controls_Element;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import Intialization.init;

public class RadioButton1 extends init{

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		Setup();
		driver.navigate().to("https://demo.guru99.com/test/radio.html");
		//Cach 1 ktra radio: ktra 1 radio duoc check chua, neu chua thi check
		WebElement radio1 = driver.findElement(By.xpath("//input[@id='vfb-7-1']"));
		WebElement radio2 = driver.findElement(By.xpath("//input[@id='vfb-7-2']"));
		WebElement radio3 = driver.findElement(By.xpath("//input[@id='vfb-7-3']"));
		if (radio1.isSelected())
		{
			System.out.println("Da duoc chon");
		}
		else {
			System.out.println("Chua duoc chon");
			radio1.click();
			System.out.println("da chon");
		}
		if ((radio2.isSelected()) || (radio3.isSelected()))
		{
			System.out.println("bi loi");
		}
		else
		{
			System.out.println("ok!!!");
		}

		//cach 2 ktra all radio deu chua duoc check
		TearDowwn();

	}

	
}
