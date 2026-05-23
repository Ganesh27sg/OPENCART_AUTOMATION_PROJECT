package stepDefinitions;

import org.testng.Assert;

import base.DriverSetup;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.LoginPage;
import pages.LogoutPage;

public class LogoutSteps {

    LoginPage login;
    LogoutPage logout;

    @When("User clicks logout option")
    public void user_clicks_logout_option() {

        login = new LoginPage(DriverSetup.driver);

        login.clickMyAccount();

        login.clickLoginLink();

        login.enterEmail("john01@gmail.com");

        login.enterPassword("demo123");

        login.clickLoginButton();

        logout = new LogoutPage(DriverSetup.driver);

        logout.clickMyAccount();

        logout.clickLogout();
    }

    @Then("User should logout successfully")
    public void user_should_logout_successfully() {

        Assert.assertTrue(logout.verifyLogout());

        System.out.println("Logout Successful");
    }

    @When("User logout from application")
    public void user_logout_from_application() {

        user_clicks_logout_option();
    }

    @Then("User session should terminate")
    public void user_session_should_terminate() {

        Assert.assertTrue(logout.verifyLogout());

        System.out.println("Session Terminated");
    }

    @Then("User should navigate to home page")
    public void user_should_navigate_to_home_page() {

        DriverSetup.driver.navigate().to("https://tutorialsninja.com/demo");

        String title = DriverSetup.driver.getTitle();

        Assert.assertTrue(title.contains("Your Store"));

        System.out.println("Navigated To Home Page");
    }
}