package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductPage {

    WebDriver driver;

    WebDriverWait wait;

    public ProductPage(WebDriver driver) {

        this.driver = driver;

        wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(20));
    }

    // LOCATORS

    By searchBox =
            By.name("search");

    By searchButton =
            By.xpath("//button[@class='btn btn-default btn-lg']");

    By productLink =
            By.linkText("HP LP3065");

    By productTitle =
            By.xpath("//div[@id='content']//h1");

    By wishlistButton =
            By.xpath("//button[@data-original-title='Add to Wish List']");

    By successMessage =
            By.xpath("//div[contains(@class,'alert-success')]");

    // NEW LOCATOR

    By addToCartButton =
            By.id("button-cart");

    // SEARCH PRODUCT

    public void searchProduct(String product) {

        driver.findElement(searchBox).clear();

        driver.findElement(searchBox).sendKeys(product);
    }

    // CLICK SEARCH

    public void clickSearch() {

        driver.findElement(searchButton).click();
    }

    // OPEN PRODUCT

    public void openProduct() {

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        productLink))
                .click();
    }

    // VERIFY PRODUCT TITLE

    public boolean verifyProductTitle() {

        return driver.findElement(productTitle)
                .isDisplayed();
    }

    // WISHLIST

    public void clickWishlist() {

        driver.findElement(wishlistButton)
                .click();
    }

    // VERIFY WISHLIST MESSAGE

    public boolean verifyWishlistMessage() {

        return driver.findElement(successMessage)
                .isDisplayed();
    }

    // ENTER PRODUCT

    public void enterProduct(String product) {

        driver.findElement(searchBox).clear();

        driver.findElement(searchBox).sendKeys(product);
    }

    // VERIFY NO PRODUCT

    public boolean verifyNoProductMessage() {

        return driver.getPageSource()
                .contains("There is no product");
    }

    // VERIFY EMPTY SEARCH

    public boolean verifyEmptySearch() {

        return driver.getPageSource()
                .contains("There is no product");
    }

    // NEW METHOD

    public void addProductToCart() {

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        addToCartButton))
                .click();

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        successMessage));

        System.out.println(
                "HP Product Added Successfully");
    }
}