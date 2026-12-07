package Test_Pckg;

import org.testng.Assert;
import org.testng.annotations.Test;

import Base_Pckg.Base_Class;

public class Login_Test extends Base_Class{
	
	@Test(priority = 1)
	public void login_verify()
	{
		lp.login_mthd("student","Password123");
	}
	
	@Test(priority = 2)
	public void login_sucess_verify()
	{
		String url=lp.url_mthd();
		Assert.assertEquals(url, "https://practicetestautomation.com/logged-in-successfully/");
		System.out.println("Login Successfully");
	}
	
	@Test(priority = 3)
	public void succ_verify() throws Exception
	{
		lp.Sucss_scrnshot();
	}

	@Test(priority = 4)
	public void logout_verify()
	{
		lp.logout_mthd();
	}
	
	@Test(priority = 5)
	public void invalid_login_verify()
	{
		lp.login_mthd("test", "123");
		
	}
	
	@Test(priority = 6)
	public void invalid_scrnshot() throws Exception
	{
		lp.invalid_screenshot();
	}
}
