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

    // UPDATED REMOVE BUTTON
    By removeButton =
            By.xpath("(//button[@data-original-title='Remove'])[1]");
    By emptyMessage =
            By.xpath("//div[@id='content']//p[contains(text(),'Your shopping cart is empty')]");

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

        WebElement searchBtn =
                wait.until(
                        ExpectedConditions.elementToBeClickable(
                                searchButton));

        searchBtn.click();

        System.out.println(
                "Search Clicked");
    }

    // CLICK ADD TO CART

    public void clickAddToCart() {

        // OPEN PRODUCT
        wait.until(
                ExpectedConditions.elementToBeClickable(
                        hpProduct))
                .click();

        // WAIT FOR ADD BUTTON
        WebElement addBtn =
                wait.until(
                        ExpectedConditions.visibilityOfElementLocated(
                                addToCart));

        // SCROLL
        js.executeScript(
                "arguments[0].scrollIntoView(true);",
                addBtn);

        // CLICK USING JS
        js.executeScript(
                "arguments[0].click();",
                addBtn);

        // WAIT FOR SUCCESS MESSAGE
        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//div[contains(@class,'alert-success')]")));

        System.out.println(
                "HP Product Added To Cart");
    }

    // OPEN CART

    public void openCart() {

        driver.get(
                "https://tutorialsninja.com/demo/index.php?route=checkout/cart");

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        quantityBox));

        System.out.println(
                "Cart Opened");
    }

    // UPDATE QUANTITY

    public void updateQuantity(String qty) {

        WebElement qtyField =
                wait.until(
                        ExpectedConditions.visibilityOfElementLocated(
                                quantityBox));

        qtyField.clear();

        qtyField.sendKeys(qty);

        WebElement updateBtn =
                wait.until(
                        ExpectedConditions.elementToBeClickable(
                                updateButton));

        js.executeScript(
                "arguments[0].click();",
                updateBtn);

        System.out.println(
                "Quantity Updated");
    }

    // REMOVE PRODUCT

    public void removeProduct() {

        WebElement removeBtn =
                wait.until(
                        ExpectedConditions.presenceOfElementLocated(
                                removeButton));

        js.executeScript(
                "arguments[0].scrollIntoView(true);",
                removeBtn);

        try {

            Thread.sleep(2000);

        } catch (Exception e) {

        }

        js.executeScript(
                "arguments[0].click();",
                removeBtn);

        System.out.println(
                "Product Removed");
    }
    // EMPTY CART MESSAGE

    public String getEmptyMessage() {

        WebElement msg =
                wait.until(
                        ExpectedConditions.visibilityOfElementLocated(
                                emptyMessage));

        return msg.getText();
    }
}