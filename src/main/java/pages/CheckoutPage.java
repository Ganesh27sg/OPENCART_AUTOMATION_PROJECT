package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage {

    WebDriver driver;

    public CheckoutPage(WebDriver driver) {

        this.driver = driver;
    }

    By product = By.linkText("HP LP3065");

    By addToCart = By.id("button-cart");

    By cartButton = By.xpath("//span[text()='Shopping Cart']");

    By checkoutButton = By.linkText("Checkout");

    By billingContinue = By.id("button-payment-address");

    By shippingContinue = By.id("button-shipping-method");

    By paymentContinue = By.id("button-payment-method");

    By confirmOrder = By.id("button-confirm");

    public void searchProduct() {

        try {
            Thread.sleep(2000);
        } catch (Exception e) {
        }

        driver.findElement(By.name("search")).sendKeys("HP");

        driver.findElement(By.xpath("//button[contains(@class,'btn-default')]")).click();
    }

    public void openProduct() {

        try {
            Thread.sleep(2000);
        } catch (Exception e) {
        }

        driver.findElement(product).click();
    }

    public void addProductToCart() {

        try {
            Thread.sleep(2000);
        } catch (Exception e) {
        }

        driver.findElement(addToCart).click();
    }

    public void openCart() {

        try {
            Thread.sleep(2000);
        } catch (Exception e) {
        }

        driver.findElement(cartButton).click();
    }

    public void clickCheckout() {

        try {
            Thread.sleep(3000);
        } catch (Exception e) {
        }

        driver.findElement(checkoutButton).click();
    }

    public boolean verifyCheckoutPage() {

        return driver.getPageSource().contains("Checkout");
    }

    public void clickBillingContinue() {

        try {
            Thread.sleep(4000);
        } catch (Exception e) {
        }

        if(driver.findElements(billingContinue).size() > 0) {

            driver.findElement(billingContinue).click();
        }
    }

    public void selectShippingMethod() {

        try {
            Thread.sleep(4000);
        } catch (Exception e) {
        }

        if(driver.findElements(By.name("agree")).size() > 0) {

            driver.findElement(By.name("agree")).click();
        }
    }

    public void clickShippingContinue() {

        try {
            Thread.sleep(4000);
        } catch (Exception e) {
        }

        if(driver.findElements(shippingContinue).size() > 0) {

            driver.findElement(shippingContinue).click();
        }
    }

    public void selectPaymentMethod() {

        try {
            Thread.sleep(4000);
        } catch (Exception e) {
        }

        if(driver.findElements(By.name("agree")).size() > 0) {

            driver.findElement(By.name("agree")).click();
        }
    }

    public void clickPaymentContinue() {

        try {
            Thread.sleep(4000);
        } catch (Exception e) {
        }

        if(driver.findElements(paymentContinue).size() > 0) {

            driver.findElement(paymentContinue).click();
        }
    }

    public void clickConfirmOrder() {

        try {
            Thread.sleep(5000);
        } catch (Exception e) {
        }

        if(driver.findElements(confirmOrder).size() > 0) {

            driver.findElement(confirmOrder).click();
        }
    }
}