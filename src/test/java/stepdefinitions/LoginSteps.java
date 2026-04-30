package stepdefinitions;


import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.LoginPage;
import utills.BaseTest;
import utills.ConfigReader;

public class LoginSteps extends BaseTest {
	
	
	LoginPage loginPage;
	
	@Given("User is on login page")
	public void openBrowser() {
		
		BaseTest.getDriver().get(ConfigReader.getProperty("url"));
		loginPage = new LoginPage(BaseTest.getDriver());
	}
	
	@When("User enters username and password")
	public void enterCredentials() {
		
		loginPage.login("standard_user", "secret_sauce");
	}
	
	@Then("User should see homepage")
	public void verifyLogin() {
		System.out.println("Login Successfully");
		
	}

}
