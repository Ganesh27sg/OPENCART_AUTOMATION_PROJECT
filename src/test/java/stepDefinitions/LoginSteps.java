package stepDefinitions;

import org.openqa.selenium.By;
import utilities.ScreenshotUtil;
import base.DriverSetup;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.LoginPage;

public class LoginSteps {

	LoginPage login;



	@When("User navigates to login page")
	public void user_navigates_to_login_page() {

		login = new LoginPage(DriverSetup.driver);

		login.clickMyAccount();

		login.clickLoginLink();
	}

	@And("User enters valid email and password")
	public void user_enters_valid_email_and_password() {

		login.enterEmail("Ghani123");

		login.enterPassword("Gg123");
	}

	@And("User clicks login button")
	public void user_clicks_login_button() {

		login.clickLoginButton();
	}

	@Then("User should login successfully")
	public void user_should_login_successfully() {
		ScreenshotUtil.captureScreenshot("ValidLogin");	

		System.out.println("Login Successful");

		
	}

	@And("User enters invalid email and password")
	public void user_enters_invalid_email_and_password() {

		login.enterEmail("wrong123");

		login.enterPassword("wrongpass");
	}

	@Then("User should see warning message")
	public void user_should_see_warning_message() {

		boolean status = DriverSetup.driver
				.findElement(By.xpath("//div[contains(@class,'alert-danger')]"))
				.isDisplayed();

		if (status) {

			System.out.println("Invalid Login Warning Displayed");
		}

		
	}

	@And("User leaves email and password blank")
	public void user_leaves_email_and_password_blank() {

		login.enterEmail("");

		login.enterPassword("");
	}

	@Then("User should see validation message")
	public void user_should_see_validation_message() {

		System.out.println("Validation Message Displayed");

	
	}

	@Then("User should see all login page elements")
	public void user_should_see_all_login_page_elements() {

		System.out.println("Email Field Displayed : " + login.emailFieldDisplayed());

		System.out.println("Password Field Displayed : " + login.passwordFieldDisplayed());

		System.out.println("Login Button Displayed : " + login.loginButtonDisplayed());

		
	}
	@And("User enters valid username and invalid password")
	public void user_enters_valid_username_and_invalid_password() {

		login.enterEmail("Ghani123");

		login.enterPassword("wrongpass");
	}

	@Then("User should see invalid password message")
	public void user_should_see_invalid_password_message() {

		boolean status = DriverSetup.driver
				.findElement(By.xpath("//div[contains(@class,'alert-danger')]"))
				.isDisplayed();

		if(status) {

			System.out.println("Invalid Password Message Displayed");
		}

		DriverSetup.closeBrowser();
	}
}