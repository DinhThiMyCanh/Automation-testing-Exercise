package Test_Browers;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class RunOnChrome {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
	/*	//Initialize a Chrome driver instance
		WebDriver driver = new ChromeDriver();
		
		//Open Google in the browser
		driver.get("https://www.google.com.vn");	
		
		//Close the browser
		driver.quit();*/
	/*	WebDriver driver=new ChromeDriver();
	    driver.get("http://www.google.com");
	    String title=driver.getTitle();
	    if(title.equals("Google"))
	    {
	      System.out.println("Pass:Title is Google");
	    }
	    else
	    {
	      System.out.println("Fail:Title is not Google: actual title is"+title);
	    }

	    String url=driver.getCurrentUrl();
	    if(url.contains("google.co.in"))
	    {
	      System.out.println("Pass: url has co.in");
	    }
	    else
	    {
	      System.out.println("Fail:url dont have co.in"+url);
	    }*/
		WebDriver driver = new ChromeDriver();
		//To maximize the window
		driver.manage().window().maximize();
		
		//To delete the cookiesdriver.manage().deleteAllCookies();
		driver.get("https://www.google.com/");
		
		//To enter the url
		driver.navigate().to("https://www.facebook.com/");
		Thread.sleep(1000);
		
		//To navigate to previous page
		driver.navigate().back();
		Thread.sleep(1000);
		
		//To navigate to next page
		driver.navigate().forward();
		Thread.sleep(1000);
		
		//Refresh current web page
		driver.navigate().refresh();
		
		driver.quit();
	  }
}
