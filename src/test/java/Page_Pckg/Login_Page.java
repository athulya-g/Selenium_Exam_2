package Page_Pckg;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.io.FileHandler;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login_Page {
	
	WebDriver driver;
	
	@FindBy(xpath="//*[@id=\"username\"]")WebElement username;
	@FindBy(xpath="//*[@id=\"password\"]")WebElement password;
	@FindBy(xpath = "//*[@id=\"submit\"]")WebElement login;
	@FindBy(xpath = "//*[@id=\"loop-container\"]/div/article/div[2]/div/div/div/a")WebElement logout;
	
	public Login_Page(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
		
	}
	
	public void login_mthd(String un,String pswd)
	{
		username.sendKeys(un);
		password.sendKeys(pswd);
		login.click();
	}
	
	public String url_mthd()
	{
		return driver.getCurrentUrl();
	}
	
	public void Sucss_scrnshot() throws Exception
	{
		File s=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(s,new File("./Screenshot/login_success.png"));
	}
	
	public void invalid_screenshot() throws Exception
	{
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,200)");
		File s=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(s,new File("./Screenshot/login_failed.png"));
	}
	public void logout_mthd()
	{
		logout.click();
	}

}
