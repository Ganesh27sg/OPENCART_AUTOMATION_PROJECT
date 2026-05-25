package stepDefinitions;

import base.DriverSetup;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.CartPage;
import pages.CheckoutPage;
import pages.LoginPage;
import pages.ProductPage;

public class CheckoutSteps {

    LoginPage login;

    ProductPage product;

    CartPage cart;

    CheckoutPage checkout;

    @When("User completes full checkout process")
    public void user_completes_full_checkout_process() {

        // LOGIN

        login = new LoginPage(
                DriverSetup.driver);

        login.clickMyAccount();

        login.clickLoginLink();

        login.enterEmail(
                "john01@gmail.com");

        login.enterPassword(
                "demo123");

        login.clickLoginButton();

        System.out.println(
                "Login Successful");

        // PRODUCT PAGE

        product = new ProductPage(
                DriverSetup.driver);

        // OPEN HP PRODUCT PAGE

        DriverSetup.driver.navigate().to(
                "https://tutorialsninja.com/demo/index.php?route=product/product&product_id=47");

        // CART PAGE

        cart = new CartPage(
                DriverSetup.driver);

        // REMOVE OLD PRODUCTS

        cart.removeAllProducts();

        // AGAIN OPEN HP PRODUCT PAGE

        DriverSetup.driver.navigate().to(
                "https://tutorialsninja.com/demo/index.php?route=product/product&product_id=47");

        // ADD HP PRODUCT

        product.addProductToCart();

        System.out.println(
                "Only HP Product Added");

        // OPEN CART

        cart.openCart();

        // CLICK CHECKOUT

        cart.clickCheckoutButton();

        // CHECKOUT PAGE

        checkout = new CheckoutPage(
                DriverSetup.driver);

        // BILLING CONTINUE

        checkout.clickBillingContinue();

        // WAIT

        try {

            Thread.sleep(3000);

        } catch (Exception e) {

        }

        // DELIVERY DETAILS CONTINUE

        checkout.clickDeliveryDetailsContinue();

        // WAIT

        try {

            Thread.sleep(3000);

        } catch (Exception e) {

        }

        // SHIPPING METHOD

        checkout.selectShippingMethod();

        // WAIT

        try {

            Thread.sleep(3000);

        } catch (Exception e) {

        }

        // PAYMENT METHOD

        checkout.selectPaymentMethod();

        // WAIT

        try {

            Thread.sleep(5000);

        } catch (Exception e) {

        }

        // CONFIRM ORDER

        checkout.confirmOrder();

        System.out.println(
                "Checkout Completed Successfully");
    }

    @Then("Order should place successfully")
    public void order_should_place_successfully() {

        try {

            Thread.sleep(5000);

        } catch (Exception e) {

        }

        if (checkout.verifyOrderSuccess()) {

            System.out.println(
                    "Order Placed Successfully");

        } else {

            System.out.println(
                    "Current URL : "
                            + DriverSetup.driver.getCurrentUrl());

            throw new RuntimeException(
                    "Order not placed successfully");
        }
    }
}