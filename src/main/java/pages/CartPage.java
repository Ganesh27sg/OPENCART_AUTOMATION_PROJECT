package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartPage {

    WebDriver driver;

    WebDriverWait wait;

    JavascriptExecutor js;

    public CartPage(WebDriver driver) {

        this.driver = driver;

        wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(20));

        js = (JavascriptExecutor) driver;
    }

    // LOCATORS

    By searchBox =
            By.name("search");

    By searchButton =
            By.xpath("//button[@class='btn btn-default btn-lg']");

    By hpProduct =
            By.linkText("HP LP3065");

    By addToCart =
            By.id("button-cart");

    By quantityBox =
            By.xpath("//input[contains(@name,'quantity')]");

    By updateButton =
            By.xpath("//button[@data-original-title='Update']");

    By removeButton =
            By.xpath("//button[@data-original-title='Remove']");

    By emptyMessage =
            By.xpath("//div[@id='content']//p[contains(text(),'Your shopping cart is empty')]");

    By checkoutButton =
            By.linkText("Checkout");

    // SEARCH PRODUCT

    public void searchProduct(String product) {

        WebElement search =
                wait.until(
                        ExpectedConditions.visibilityOfElementLocated(
                                searchBox));

        search.clear();

        search.sendKeys(product);
    }

    // CLICK SEARCH

    public void clickSearch() {

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        searchButton))
                .click();

        System.out.println(
                "Search Clicked");
    }

    // CLICK ADD TO CART

    public void clickAddToCart() {

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        hpProduct))
                .click();

        WebElement addBtn =
                wait.until(
                        ExpectedConditions.elementToBeClickable(
                                addToCart));

        js.executeScript(
                "arguments[0].scrollIntoView(true);",
                addBtn);

        js.executeScript(
                "arguments[0].click();",
                addBtn);

        System.out.println(
                "HP Product Added To Cart");
    }

    // OPEN CART

    public void openCart() {

        driver.get(
                "https://tutorialsninja.com/demo/index.php?route=checkout/cart");

        System.out.println(
                "Cart Opened");
    }

    // REMOVE ALL PRODUCTS

    public void removeAllProducts() {

        openCart();

        while (driver.findElements(removeButton)
                .size() > 0) {

            WebElement removeBtn =
                    wait.until(
                            ExpectedConditions.elementToBeClickable(
                                    removeButton));

            js.executeScript(
                    "arguments[0].click();",
                    removeBtn);

            try {

                Thread.sleep(2000);

            } catch (Exception e) {

            }
        }

        System.out.println(
                "All Old Products Removed");
    }

    // UPDATE QUANTITY

    public void updateQuantity(String qty) {

        WebElement qtyBox =
                wait.until(
                        ExpectedConditions.visibilityOfElementLocated(
                                quantityBox));

        qtyBox.clear();

        qtyBox.sendKeys(qty);

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        updateButton))
                .click();

        System.out.println(
                "Quantity Updated");
    }

    // REMOVE PRODUCT

    public void removeProduct() {

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        removeButton))
                .click();

        System.out.println(
                "Product Removed");
    }

    // EMPTY MESSAGE

    public String getEmptyMessage() {

        WebElement msg =
                wait.until(
                        ExpectedConditions.visibilityOfElementLocated(
                                emptyMessage));

        return msg.getText();
    }

    // CLICK CHECKOUT BUTTON

    public void clickCheckoutButton() {

        WebElement btn =
                wait.until(
                        ExpectedConditions.elementToBeClickable(
                                checkoutButton));

        js.executeScript(
                "arguments[0].scrollIntoView(true);",
                btn);

        js.executeScript(
                "arguments[0].click();",
                btn);

        System.out.println(
                "Checkout Button Clicked");
    }
}