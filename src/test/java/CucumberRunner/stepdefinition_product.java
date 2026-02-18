package CucumberRunner;

import java.util.Properties;

import PageObject.HomePage;
import PageObject.LoginPage;
import PageObject.Productorders;
import PageObject.TestBaseCommon;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utilities.ConfigReader;

public class stepdefinition_product extends TestBaseCommon{
	
    Properties prop = ConfigReader.getProperties();
	
	LoginPage lp;
	Productorders po;
	
	@Given("user on login page")
	public void user_on_login_page() {
		String url = prop.getProperty("url");
		 String browser = prop.getProperty("browser");
		
		 stepdefinition_product.crossbrowser(browser);
		 stepdefinition_product.maximize();
		 stepdefinition_product.geturl(url);
	    
		
		
		lp= new LoginPage();
		po = new Productorders();
		lp.Logincrent("standard_user", "secret_sauce");
		lp.loginbutton();
	    
	}
	@When("user can see the product page")
	public void user_can_see_the_product_page() {
		po.validatepage();


	}
	@Then("user choose the perticular option from dropdown")
	public void user_choose_the_perticular_option_from_dropdown() {
		 String drop = prop.getProperty("slect");

		po.dropdown(drop);


	}
	
	@Then("close the browsers")
	public void close_the_browsers() {
		stepdefinition_product.teardown();
		
	    
	}





}
