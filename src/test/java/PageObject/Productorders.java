package PageObject;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class Productorders extends TestBaseCommon {
	
	public Productorders()
	{
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(xpath="//select[@class='product_sort_container']")
	public static WebElement drop;
	
	@FindBy(xpath="//div[text()='Swag Labs']")
	public static WebElement logo;
	
	public static void dropdown(String value)
	{
		Select sel = new Select(drop);
		sel.selectByVisibleText(value);
	}
	
	public static void validatepage()
	{
		String act=logo.getText();
		System.out.println(act);
		String exc="Swag Labs";
		System.out.println(exc);
		if(act.equals(exc))
		{
			System.out.println("test case pass");
		}
	}
	
	

}
