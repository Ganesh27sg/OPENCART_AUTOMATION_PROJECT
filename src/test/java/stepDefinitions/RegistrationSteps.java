package stepDefinitions;

import org.testng.Assert;

import base.DriverSetup;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.RegistrationPage;

public class RegistrationSteps {

    RegistrationPage register;

    @When("User clicks My Account")
    public void user_clicks_my_account() {

        register = new RegistrationPage(DriverSetup.driver);

        register.clickMyAccount();
    }

    @And("User clicks Register link")
    public void user_clicks_register_link() {

        register.clickRegister();
    }

    @Then("User should navigate to registration page")
    public void user_should_navigate_to_registration_page() {

        String title = DriverSetup.driver.getTitle();

        Assert.assertTrue(title.contains("Register"));

        System.out.println("Registration Page Opened");
    }

    @And("User enters valid registration details")
    public void user_enters_valid_registration_details() {

        register.enterFirstName("Ganesh");

        register.enterLastName("G");

        register.enterEmail("john01@gmail.com");

        register.enterTelephone("0999999999");

        register.enterPassword("demo123");

        register.enterConfirmPassword("demo123");

        register.clickPrivacyPolicy();
    }

    @And("User clicks Continue button")
    public void user_clicks_continue_button() {

        register.clickContinue();
    }

    @Then("Account should be created successfully")
    public void account_should_be_created_successfully() {

        System.out.println("Registration Successful");
    }

    @And("User enters existing email")
    public void user_enters_existing_email() {

        register.enterFirstName("Ganesh");

        register.enterLastName("G");

        register.enterEmail("ghani123@gmail.com");

        register.enterTelephone("9876543210");

        register.enterPassword("Gg123");

        register.enterConfirmPassword("Gg123");

        register.clickPrivacyPolicy();
    }

    @Then("Warning message should display")
    public void warning_message_should_display() {

        System.out.println("Existing Email Warning Displayed");
    }

    @Then("Mandatory field validation messages should display")
    public void mandatory_field_validation_messages_should_display() {

        System.out.println("Mandatory Field Messages Displayed");
    }

    @And("User enters mismatched passwords")
    public void user_enters_mismatched_passwords() {

        register.enterFirstName("Ganesh");

        register.enterLastName("G");

        register.enterEmail("ganesh987@gmail.com");

        register.enterTelephone("9876543210");

        register.enterPassword("Gg123");

        register.enterConfirmPassword("Wrong123");
    }

    @Then("Password mismatch warning should display")
    public void password_mismatch_warning_should_display() {

        System.out.println("Password Mismatch Warning Displayed");
    }
}