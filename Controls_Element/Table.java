package Controls_Element;

import java.util.List;

import javax.lang.model.element.Element;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import Intialization.init;

public class Table extends init {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		/*Trang 87 (Sách 2022)
		 * Bước 1: Mở trang web
			Bước 2: Xác định Table element qua thẻ <table>
			Bước 3:  Tìm ra có bao nhiêu hàng trên bảng thông qua thẻ <tr>
			Bước 4: Khi đã tìm thấy cell trong bảng, chúng ta sẽ in nội dung văn bản của ô đó.
		 * Table: thẻ <Table> tagName, <tr> dòng, <td> là dữ liệu là 1 cell
		 */
		Setup();
		driver.get("http://practice.bpbonline.com");
		
		//Tìm Table
		WebElement productTable = driver.findElement(By.tagName("table"));
		
		//Tìm các dòng trên Table
		List<WebElement> rows = productTable.findElements(By.xpath("//tbody/tr"));
		int count =0;
		String content="";
		for (WebElement row:rows)
		{
			//Tìm giá trị trên cell
			List<WebElement> cols = row.findElements(By.xpath("td"));
			for (WebElement col:cols)
			{
				//In nội dung cell
				content = col.getText();
				System.out.println(content);
				
			/*	//Lấy giá product
				int vt = content.lastIndexOf('$');
				float gia =Float.parseFloat(content.substring(vt+1));
				System.out.println(gia*2);
				
			/*	//Lấy tên product
				int vt = content.lastIndexOf('$');
				String product =content.substring(0,vt-1);
				System.out.println(product +":"+product.length());*/
				count++;
			}
		}
		System.out.println("So luong mat hang:"+count);
		
		TearDowwn();

	}

}
