package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

	WebDriver driver;

	public LoginPage(WebDriver driver) {

		this.driver = driver;
	}

	By myAccount = By.xpath("//span[text()='My Account']");

	By loginLink = By.linkText("Login");

	By email = By.id("input-email");

	By password = By.id("input-password");

	By loginBtn = By.xpath("//input[@value='Login']");

	public LoginPage(WebDriver driver, boolean dummy) {
		this.driver = driver;
	}

	public void clickMyAccount() {

		driver.findElement(myAccount).click();
	}

	public void clickLoginLink() {

		driver.findElement(loginLink).click();
	}

	public void enterEmail(String mail) {

		driver.findElement(email).sendKeys(mail);
	}

	public void enterPassword(String pass) {

		driver.findElement(password).sendKeys(pass);
	}

	public void clickLoginButton() {

		driver.findElement(loginBtn).click();
	}

	public boolean emailFieldDisplayed() {

		return driver.findElement(email).isDisplayed();
	}

	public boolean passwordFieldDisplayed() {

		return driver.findElement(password).isDisplayed();
	}

	public boolean loginButtonDisplayed() {

		return driver.findElement(loginBtn).isDisplayed();
	}
}