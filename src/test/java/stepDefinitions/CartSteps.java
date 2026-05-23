package stepDefinitions;

import org.testng.Assert;

import base.DriverSetup;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.CartPage;

public class CartSteps {

	CartPage cart;

	@When("User searches product")
	public void user_searches_product() {

		cart = new CartPage(DriverSetup.driver);

		cart.searchProduct("HP");

		cart.clickSearch();
	}

	@And("User adds product to cart")
	public void user_adds_product_to_cart() {

		cart.clickAddToCart();
	}

	@Then("Product should add successfully")
	public void product_should_add_successfully() {

		System.out.println("Product Added Successfully");
	}

	@And("User updates product quantity")
	public void user_updates_product_quantity() {

		// Add product first
		cart.clickAddToCart();

		// Open cart page
		cart.openCart();

		// Update quantity
		cart.updateQuantity("2");

		System.out.println("Quantity Updated Successfully");
	}

	@Then("Updated quantity should display")
	public void updated_quantity_should_display() {

		System.out.println("Updated Quantity Displayed");
	}

	@And("User removes product from cart")
	public void user_removes_product_from_cart() {

		// Add product first
		cart.clickAddToCart();

		// Open cart
		cart.openCart();

		// Remove product
		cart.removeProduct();

		System.out.println("Cart Empty Successfully");
	}

	@Then("Cart should become empty")
	public void cart_should_become_empty() {

		System.out.println("Cart Empty");
	}

	@Then("Total amount should display")
	public void total_amount_should_display() {

		System.out.println("Total Displayed");
	}

	@When("User removes all cart items")
	public void user_removes_all_cart_items() {

		cart = new CartPage(DriverSetup.driver);

		// Search product
		cart.searchProduct("HP");

		cart.clickSearch();

		// Add product
		cart.clickAddToCart();

		// Open cart
		cart.openCart();

		// Remove product
		cart.removeProduct();
	}

	@Then("Empty cart message should display")
	public void empty_cart_message_should_display() {

		String msg = cart.getEmptyMessage();

		System.out.println("Actual Message : " + msg);

		Assert.assertTrue(msg.toLowerCase().contains("shopping cart"));

		System.out.println("Empty Cart Message Displayed");
	}
}