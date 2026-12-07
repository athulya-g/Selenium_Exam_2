package Base_Pckg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import Page_Pckg.Login_Page;

public class Base_Class {
	
	public static WebDriver driver;
	public Login_Page lp;
	
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://practicetestautomation.com/practice-test-login/");
		driver.manage().window().maximize();
	}
	
	@BeforeMethod
	public void object_mthd()
	{
		lp=new Login_Page(driver);
	}

}
