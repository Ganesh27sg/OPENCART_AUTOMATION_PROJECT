package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CheckoutPage {

    WebDriver driver;

    WebDriverWait wait;

    JavascriptExecutor js;

    public CheckoutPage(WebDriver driver) {

        this.driver = driver;

        wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(20));

        js = (JavascriptExecutor) driver;
    }

    // LOCATORS

    By checkoutButton =
            By.linkText("Checkout");

    By billingContinue =
            By.id("button-payment-address");

    By deliveryDetailsContinue =
            By.id("button-shipping-address");

    By shippingContinue =
            By.id("button-shipping-method");

    By agreeCheckbox =
            By.name("agree");

    By paymentContinue =
            By.id("button-payment-method");

    By confirmButton =
            By.id("button-confirm");

    By successMessage =
            By.xpath("//h1[contains(text(),'Your order has been placed!')]");

    // OPEN CHECKOUT PAGE

    public void openCheckoutPage() {

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        checkoutButton))
                .click();

        System.out.println(
                "Checkout Page Opened");
    }

    // VERIFY CHECKOUT PAGE

    public boolean verifyCheckoutPage() {

        return driver.getCurrentUrl()
                .contains("checkout");
    }

    // BILLING CONTINUE

    public void clickBillingContinue() {

        WebElement btn =
                wait.until(
                        ExpectedConditions.elementToBeClickable(
                                billingContinue));

        js.executeScript(
                "arguments[0].scrollIntoView(true);",
                btn);

        js.executeScript(
                "arguments[0].click();",
                btn);

        System.out.println(
                "Billing Continue Clicked");
    }

    // DELIVERY DETAILS CONTINUE

    public void clickDeliveryDetailsContinue() {

        WebElement btn =
                wait.until(
                        ExpectedConditions.elementToBeClickable(
                                deliveryDetailsContinue));

        js.executeScript(
                "arguments[0].scrollIntoView(true);",
                btn);

        js.executeScript(
                "arguments[0].click();",
                btn);

        System.out.println(
                "Delivery Details Continue Clicked");
    }

    // SHIPPING METHOD

    public void selectShippingMethod() {

        WebElement btn =
                wait.until(
                        ExpectedConditions.elementToBeClickable(
                                shippingContinue));

        js.executeScript(
                "arguments[0].scrollIntoView(true);",
                btn);

        js.executeScript(
                "arguments[0].click();",
                btn);

        System.out.println(
                "Shipping Method Continue Clicked");
    }

    // PAYMENT METHOD

    public void selectPaymentMethod() {

        WebElement checkbox =
                wait.until(
                        ExpectedConditions.elementToBeClickable(
                                agreeCheckbox));

        if (!checkbox.isSelected()) {

            js.executeScript(
                    "arguments[0].click();",
                    checkbox);
        }

        WebElement btn =
                wait.until(
                        ExpectedConditions.elementToBeClickable(
                                paymentContinue));

        js.executeScript(
                "arguments[0].scrollIntoView(true);",
                btn);

        js.executeScript(
                "arguments[0].click();",
                btn);

        System.out.println(
                "Payment Method Selected");
    }

    // CONFIRM ORDER

    public void confirmOrder() {

        WebElement btn =
                wait.until(
                        ExpectedConditions.elementToBeClickable(
                                confirmButton));

        js.executeScript(
                "arguments[0].scrollIntoView(true);",
                btn);

        js.executeScript(
                "arguments[0].click();",
                btn);

        System.out.println(
                "Order Confirmed");
    }

    // VERIFY ORDER SUCCESS

    public boolean verifyOrderSuccess() {

        try {

            WebElement success =
                    wait.until(
                            ExpectedConditions.visibilityOfElementLocated(
                                    successMessage));

            return success.isDisplayed();

        } catch (Exception e) {

            return false;
        }
    }
}