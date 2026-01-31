package Controls_Element;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import Intialization.init;

public class DropDownBox2 extends init{

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		Setup();
		driver.navigate().to("https://demo.guru99.com/test/newtours/register.php");
		//Lay the Element cua html
		WebElement element = driver.findElement(By.xpath("//select[@name='country']"));
		
		//Khai bao kieu doi tuong cho element tren DropDown
		Select select = new Select(element);
		
		//Chon phan tu dau tien = index
		
		select.selectByIndex(0);
		System.out.println("Da chon ALBANA");
		
		
		//Chon phan tu = value
		select.selectByValue("ANGOLA");
		System.out.println("Da chon ANGOLA");
		
		//Chon phan tu theo gia tri hien thi
		select.selectByVisibleText("ARUBA");
		System.out.println("Da chon ARUBA");
		
		
		//Ktra co duoc chon nhieu muc khong
		if (select.isMultiple())
		{
			System.out.println("Cho chọn multi");
		}else
		{
			System.out.println("No Multi");
		}
		
		//So muc trong list dropdown
		System.out.println(select.getOptions().size());
		
		//Lay option mac dinh dau tien da chon
		String st =select.getFirstSelectedOption().getText();
		System.out.println(st);
		
		if (st.equals("ALBANA"))
		{
			System.out.println("dung ALBANA");
		}else
		{
			System.out.println("Sai ALBANA");//Kqua "Sai ALBANA" vì ARUBA duoc chon sau cung
		}
		
		//Lay tat ca cac muc trong dropdown
		List<WebElement> getAllOption = select.getOptions();
		for (int i=0; i<getAllOption.size(); i++)
		{
			System.out.println(getAllOption.get(i).getAttribute("value")); //Hoac get(i).getText();
		}
	//	TearDowwn();

	}

}
