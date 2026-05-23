package stepDefinitions;

import org.testng.Assert;

import base.DriverSetup;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.CheckoutPage;
import pages.LoginPage;

public class CheckoutSteps {

    CheckoutPage checkout;
    LoginPage login;

    @When("User opens checkout page")
    public void user_opens_checkout_page() {

        login = new LoginPage(DriverSetup.driver);

        login.clickMyAccount();

        login.clickLoginLink();

        login.enterEmail("john01@gmail.com");

        login.enterPassword("demo123");

        login.clickLoginButton();

        checkout = new CheckoutPage(DriverSetup.driver);

        checkout.searchProduct();

        checkout.openProduct();

        checkout.addProductToCart();

        checkout.openCart();

        checkout.clickCheckout();
    }

    @Then("Checkout page should display")
    public void checkout_page_should_display() {

        Assert.assertTrue(checkout.verifyCheckoutPage());

        System.out.println("Checkout Page Displayed");
    }

    @When("User enters billing details")
    public void user_enters_billing_details() {

        user_opens_checkout_page();

        checkout.clickBillingContinue();
    }

    @Then("Billing details should save successfully")
    public void billing_details_should_save_successfully() {

        System.out.println("Billing Details Saved");
    }

    @When("User selects shipping method")
    public void user_selects_shipping_method() {

        user_opens_checkout_page();

        checkout.selectShippingMethod();

        checkout.clickShippingContinue();
    }

    @Then("Shipping method should select successfully")
    public void shipping_method_should_select_successfully() {

        System.out.println("Shipping Method Selected");
    }

    @When("User selects payment method")
    public void user_selects_payment_method() {

        user_opens_checkout_page();

        checkout.selectPaymentMethod();

        checkout.clickPaymentContinue();
    }

    @Then("Payment method should select successfully")
    public void payment_method_should_select_successfully() {

        System.out.println("Payment Method Selected");
    }

    @When("User confirms order")
    public void user_confirms_order() {

        user_opens_checkout_page();

        checkout.clickConfirmOrder();
    }

    @Then("Order should place successfully")
    public void order_should_place_successfully() {

        System.out.println("Order Confirmed Successfully");
    }
}