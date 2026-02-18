package PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends TestBaseCommon{
	
	//public WebDriver driver;
	
	public LoginPage()
	{
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(xpath = "//input[@name='user-name']")
	private WebElement un;
	
	@FindBy(xpath = "//input[@name='password']")
	private  WebElement pass;
	
	@FindBy(xpath = "//input[@value='Login']")
	private  WebElement log;
	
	public void Logincrent(String username, String Password)
	{
		un.sendKeys(username);
		pass.sendKeys(Password);
	}
	
	public void loginbutton()
	{
		log.click();
	}
	

}
