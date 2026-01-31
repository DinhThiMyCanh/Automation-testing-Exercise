package PageFactory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Logout {
	WebDriver driver;

	@FindBy(linkText = "Log Off")
	WebElement logoffLnk;

	@FindBy(linkText = "Continue")
	WebElement continueLnk;

	public Logout(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public void logOffClick() {
		logoffLnk.click();
	}

	public void ctnClick() {
		continueLnk.click();
	}

	public void logOff() {
		logOffClick();
		ctnClick();
	}

}
