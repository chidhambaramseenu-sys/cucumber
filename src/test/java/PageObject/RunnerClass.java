package PageObject;

public class RunnerClass {

	public static void main(String[] args) {
		
		TestBaseCommon.browsersetup();
		TestBaseCommon.maximize();
		TestBaseCommon.geturl("https://www.saucedemo.com/");
		LoginPage lo = new LoginPage();
		lo.Logincrent("standard_user", "secret_sauce");
		lo.loginbutton();
		HomePage hp = new HomePage();
		hp.validation();
		hp.valiodationif();
		Homepagefilters hpf = new Homepagefilters();
		Homepagefilters.selct("Price (high to low)");
		Homepagefilters.selct("Price (low to high)");
		Homepagefilters.selct("Name (Z to A)");
		Homepagefilters.selct("Name (A to Z)");

		
		
		//TestBaseCommon.teardown();

	}

}
