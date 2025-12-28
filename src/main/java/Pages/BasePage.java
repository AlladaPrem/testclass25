package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BasePage {

	public static WebDriver driver;
	
	public void getdriver()
	{
		 driver = new ChromeDriver();
		 driver.get("https://tenant2112.wavity.info/");
		 
	}
}
