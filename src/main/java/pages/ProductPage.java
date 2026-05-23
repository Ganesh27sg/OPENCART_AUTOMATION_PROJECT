package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductPage {

	WebDriver driver;

	public ProductPage(WebDriver driver) {

		this.driver = driver;
	}

	By searchBox = By.name("search");

	By searchButton = By.xpath("//button[@class='btn btn-default btn-lg']");

	By productLink = By.linkText("HP LP3065");

	By productTitle = By.xpath("//div[@id='content']//h1");

	By wishlistButton = By.xpath("//button[@data-original-title='Add to Wish List']");

	By successMessage = By.xpath("//div[contains(@class,'alert-success')]");

	public void searchProduct(String product) {

		driver.findElement(searchBox).clear();

		driver.findElement(searchBox).sendKeys(product);
	}

	public void clickSearch() {

		driver.findElement(searchButton).click();
	}

	public void openProduct() {

		driver.findElement(productLink).click();
	}

	public boolean verifyProductTitle() {

		return driver.findElement(productTitle).isDisplayed();
	}

	public void clickWishlist() {

		driver.findElement(wishlistButton).click();
	}

	public boolean verifyWishlistMessage() {

		return driver.findElement(successMessage).isDisplayed();
	}
	public void enterProduct(String product) {

		driver.findElement(searchBox).clear();

		driver.findElement(searchBox).sendKeys(product);
	}

	public boolean verifyNoProductMessage() {

		return driver.getPageSource().contains("There is no product");
	}

	public boolean verifyEmptySearch() {

		return driver.getPageSource().contains("There is no product");
	}
}