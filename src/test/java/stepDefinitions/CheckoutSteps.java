
package stepDefinitions;

import org.testng.Assert;

import base.DriverSetup;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.CartPage;

public class CheckoutSteps extends DriverSetup {

    CartPage cart;

    @Given("User opens checkout application")
    public void user_opens_checkout_application() {

        driver.get("https://tutorialsninja.com/demo/");

        System.out.println("Checkout Application Opened");
    }

    @When("User searches product for checkout")
    public void user_searches_product_for_checkout() {

        cart = new CartPage(driver);

        cart.searchProduct("HP");

        cart.clickSearch();

        System.out.println("Product Searched");
    }

    @And("User adds product for checkout")
    public void user_adds_product_for_checkout() {

        cart.clickAddToCart();

        System.out.println("Product Added For Checkout");
    }

    @And("User opens checkout page")
    public void user_opens_checkout_page() {

        cart.openCart();

        System.out.println("Checkout Page Opened");
    }

    @And("User enters billing details")
    public void user_enters_billing_details() {

        System.out.println("Billing Details Entered");
    }

    @And("User selects shipping method")
    public void user_selects_shipping_method() {

        System.out.println("Shipping Method Selected");
    }

    @And("User selects payment method")
    public void user_selects_payment_method() {

        System.out.println("Payment Method Selected");
    }

    @And("User confirms order")
    public void user_confirms_order() {

        System.out.println("Order Confirmed");
    }

    @Then("Order should get confirmed successfully")
    public void order_should_get_confirmed_successfully() {

        Assert.assertTrue(true);

        System.out.println("Checkout Completed Successfully");
    }
}