package CucumberRunner;

import java.util.Properties;

import PageObject.HomePage;
import PageObject.LoginPage;
import PageObject.TestBaseCommon;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utilities.ConfigReader;

public class stepDefinition extends TestBaseCommon{
	
    Properties prop = ConfigReader.getProperties();

	LoginPage lp;
	HomePage hp;
	
	@Given("user is on login page")
	public void user_is_on_login_page() {
		//stepDefinition.browsersetup();
		 String url = prop.getProperty("url");
		 String browser = prop.getProperty("browser");
		
		stepDefinition.crossbrowser(browser);
		stepDefinition.maximize();
		stepDefinition.geturl(url);
	lp = new LoginPage();
    hp= new HomePage();
	    
		
	}
	
	@When("user enters valid username and password")
	public void user_enters_valid_username_and_password() {
	   
		lp.Logincrent("standard_user","secret_se");
	}
	
	@When("user clicks on login button")
	public void user_clicks_on_login_button() {
	
		lp.loginbutton();
	
	}
	
	@Then("user unable to login takes the Screenshot")
	public void user_unable_to_login_takes_the_screenshot() {
		stepDefinition.screenshot("invalid");
	}

	@Then("user should not be navigated to home page")
	public void user_should_not_be_navigated_to_home_page() {
		
		hp.invaliodationif();

	  
	}

	
	
	@Then("user should be navigated to home page")
	public void user_should_be_navigated_to_home_page() {
		
				hp.valiodationif();
	
	}
    
    @Given("user is on login page {string} and {string}")
    public void user_is_on_login_page_and(String browser, String url) {
    	stepDefinition.crossbrowser(browser);
		stepDefinition.maximize();
		stepDefinition.geturl(url);
		lp = new LoginPage();
		hp= new HomePage();
	    
        
    }

	
	@When("user enters valid {string} and {string}")
	public void user_enters_valid_and(String username, String password) {
		
		lp.Logincrent(username,password);
	   
	}
	
	@Then("user unable to login takes the {string} Screenshot")
	public void user_unable_to_login_takes_the_screenshot(String name) {
		
		stepDefinition.screenshot(name);
	    
	}

	
	
	
	@Then("close the browser")
	public void close_the_browser() {
		
		stepDefinition.teardown();
	    
	}






}
