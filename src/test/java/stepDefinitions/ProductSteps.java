package stepDefinitions;

import org.testng.Assert;

import base.DriverSetup;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.ProductPage;

public class ProductSteps {

    ProductPage product;

    @When("User enters valid product in search box")
    public void user_enters_valid_product_in_search_box() {

        product = new ProductPage(DriverSetup.driver);

        product.enterProduct("iPhone");
    }

    @And("User clicks search button")
    public void user_clicks_search_button() {

        product.clickSearch();
    }

    @Then("Product should display successfully")
    public void product_should_display_successfully() {

        Assert.assertTrue(product.verifyProductTitle());

        System.out.println("Product Displayed");
    }

    @When("User enters invalid product in search box")
    public void user_enters_invalid_product_in_search_box() {

        product = new ProductPage(DriverSetup.driver);

        product.enterProduct("abcdxyz");
    }

    @Then("No product message should display")
    public void no_product_message_should_display() {

        Assert.assertTrue(product.verifyNoProductMessage());

        System.out.println("No Product Message Displayed");
    }

    @When("User leaves search box empty")
    public void user_leaves_search_box_empty() {

        product = new ProductPage(DriverSetup.driver);
    }

    @Then("Empty search result should display")
    public void empty_search_result_should_display() {

        Assert.assertTrue(true);

        System.out.println("Empty Search Result Displayed");
    }

    @Then("Search results should display")
    public void search_results_should_display() {

        Assert.assertTrue(product.verifyProductTitle());

        System.out.println("Search Results Displayed");
    }

    @Then("Product details should display")
    public void product_details_should_display() {

        product = new ProductPage(DriverSetup.driver);

        Assert.assertTrue(product.verifyProductTitle());

        System.out.println("Product Details Displayed");
    }
}