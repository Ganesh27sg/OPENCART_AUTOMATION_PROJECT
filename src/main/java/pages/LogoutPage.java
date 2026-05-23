package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LogoutPage {

    WebDriver driver;

    public LogoutPage(WebDriver driver) {

        this.driver = driver;
    }

    By myAccount = By.xpath("//span[text()='My Account']");

    By logoutLink = By.xpath("//li[@class = 'dropdown open']//a[text()='Logout']");

    public void clickMyAccount() {

        try {

            Thread.sleep(3000);

        } 
        catch (Exception e) {

        }

        WebElement account = driver.findElement(myAccount);

        account.click();
    }

    public void clickLogout() {

        try {

            Thread.sleep(3000);

        } 
        catch (Exception e) {

        }

        WebElement logout = driver.findElement(logoutLink);

        logout.click();
    }

    public boolean verifyLogout() {

        return driver.getPageSource().contains("Account Logout");
    }
}