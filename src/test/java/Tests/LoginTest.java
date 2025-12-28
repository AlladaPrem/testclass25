package Tests;

import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import Pages.loginpage;

public class LoginTest extends BaseTest {

	
	@Test()
	public void test2() throws InterruptedException
	{
		loginpage yu = new loginpage();
		yu.EnterCredentilas("", "");
	}
}
