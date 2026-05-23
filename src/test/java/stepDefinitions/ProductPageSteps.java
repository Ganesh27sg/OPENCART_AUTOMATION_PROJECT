package stepDefinitions;

import org.testng.Assert;

import base.DriverSetup;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.ProductPage;

public class ProductPageSteps {

    ProductPage product;

    @When("User searches valid product")
    public void user_searches_valid_product() {

        product = new ProductPage(DriverSetup.driver);

        product.searchProduct("HP");

        product.clickSearch();
    }

    @And("User opens product page")
    public void user_opens_product_page() {

        product.openProduct();
    }

   

    @And("User clicks wishlist button")
    public void user_clicks_wishlist_button() {

        product.clickWishlist();
    }

    @Then("Wishlist message should display")
    public void wishlist_message_should_display() {

        Assert.assertTrue(product.verifyWishlistMessage());

        System.out.println("Wishlist Message Displayed");
    }
}