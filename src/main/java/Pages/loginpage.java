package Pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import util.ScreenshotUtil;

public class loginpage extends BasePage{
	
	
	//xpath
	By usernameinput = By.xpath("//span[@class=\"source-text\" and text()=' Auto ID ']");		
	By passwordinput = By.xpath("//span[@class=\"source-text\" and text()=' Date ']");
	
	
    public void EnterCredentilas(String Username ,String Password) throws InterruptedException
    {
    	getdriver();
    	WebElement source = driver.findElement(
    		    By.xpath("//span[normalize-space()='Auto ID']/ancestor::li//span[@class='material-symbols-outlined widget-icon']")
    		);

    		WebElement target = driver.findElement(
    		    By.xpath("//span[normalize-space()='Date']/ancestor::li//span[@class='material-symbols-outlined widget-icon']")
    		);

    		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", target);

    		Thread.sleep(300);
    		int sourceY = source.getLocation().getY();
    		int targetY = target.getLocation().getY();

    		
    		int offsetY = targetY - sourceY - 20; 
    		
    		Actions actions = new Actions(driver);
    		actions.moveToElement(source).clickAndHold().perform();

    		int steps = Math.abs(offsetY);
    		int stepSize = 5;  
    		int direction = offsetY > 0 ? 1 : -1;

    		for (int i = 0; i < steps; i += stepSize) {
    		    actions.moveByOffset(0, stepSize * direction).pause(Duration.ofMillis(20)).perform();
    		}

    		actions.release().perform();
    		
    		Thread.sleep(500);
    	System.out.println("test");
    }
}
