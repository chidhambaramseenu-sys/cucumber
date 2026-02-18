package PageObject;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class HomePage extends TestBaseCommon{
	
	
       //public WebDriver driver;
	
	public HomePage()
	{
		
		PageFactory.initElements(driver,this);
	}
	
	@FindBy (xpath="//a[text()='Facebook']") 
	private WebElement facebook;
	
	@FindBy (xpath="//a[text()='LinkedIn']") 
	private WebElement link;
	
	
	@FindBy (xpath="//button[@class='error-button']")
	private WebElement erro;
	
	
	public  void validation()
	{
		wait.until (ExpectedConditions.visibilityOf(facebook));
		System.out.println("Test caes pass");
	}
	
	
	
	public  void valiodationif()
	{
		String act=link.getText();
		System.out.println(act);
		String exp ="LinkedIn";
		System.out.println(exp);
		if(act.equals(exp))
		{
			System.out.println("test case pass");
		}
	}
	
	public  void invaliodationif()
	{
		String act=erro.getText();
		System.out.println(act);
		String exp ="Epic sadface: Username and password do not match any user in this service";
		System.out.println(exp);
		if(act.equals(exp))
		{
			System.out.println("test case pass");
		}
	}
	
	

}
