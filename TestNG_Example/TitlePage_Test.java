package TestNG_Example;

import org.testng.annotations.Test;

import Intialization.init;

import org.testng.annotations.BeforeMethod;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;

public class TitlePage_Test extends init {
	@Test
	public void Title_Page() {
		String url = "https://www.youtube.com/";
		driver.get(url);

		String expectedTitle = "YouTube_12";
		// getTitle() hàm lấy title của trang web
		String actualTitle = driver.getTitle();

		// So sánh kết quả thực tế với mong đợi
		Assert.assertEquals(actualTitle, expectedTitle);

	}

	@BeforeMethod
	public void beforeMethod() {
		Setup();

	}

	@AfterMethod
	public void afterMethod() throws Exception {
		TearDowwn();
	}

}
