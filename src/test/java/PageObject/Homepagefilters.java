package PageObject;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class Homepagefilters extends TestBaseCommon{
	
	public Homepagefilters()
	{
		PageFactory.initElements(driver, this);
	}
	
	@FindBy (xpath="//select[@class='product_sort_container']")
	public static WebElement sel;
	
	
	public static void selct(String user)
	{
		Select se= new Select(sel);
		se.selectByVisibleText(user);
		String text = se.getFirstSelectedOption().getText();
		System.out.println(text);
		
		
	}

}
