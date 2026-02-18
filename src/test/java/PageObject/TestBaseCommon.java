package PageObject;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TestBaseCommon {
	
	public static  WebDriver driver;
	public static  WebDriverWait wait;
	
	
	public static void browsersetup()
	{
		ChromeOptions co = new ChromeOptions();
		co.addArguments("--guest");
		driver = new ChromeDriver(co);
		wait = new WebDriverWait(driver,Duration.ofSeconds(10));		
		
	}
	
	
	public static void crossbrowser(String brow)
	{
		if(brow.equals("chrome"))
		{
			ChromeOptions co = new ChromeOptions();
			co.addArguments("--guest");
			driver = new ChromeDriver(co);
			wait = new WebDriverWait(driver,Duration.ofSeconds(10));		
			
		}
		else if(brow.equals("edge"))
		{
			EdgeOptions eo = new EdgeOptions();
			eo.addArguments("--guest");
			driver = new EdgeDriver(eo);
			wait = new WebDriverWait(driver,Duration.ofSeconds(10));		
				
			
		}
	}
	
	public static void maximize()
	{
		driver.manage().window().maximize();
	}
	
	public static void geturl(String url)
	{
		driver.get(url);
	}
	
	public static void teardown()
	{
		driver.quit();
	}
	
	public static void screenshot(String name)
	{
		try
		{
		TakesScreenshot ts =  (TakesScreenshot)driver;
		File cap = ts.getScreenshotAs(OutputType.FILE);
		File des = new File("C:\\Workspace\\SeleniumAutomation\\pom\\target\\"+name+".png");
		FileHandler.copy(cap, des);
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
		
	}

}
