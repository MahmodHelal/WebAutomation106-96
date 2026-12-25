package pages.LoginForm;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SecureAreaPage {
    WebDriver driver;

    By flashMessageLocator = By.id("flash");
    By titleLocator = By.tagName("h2");
    By loggedInUserLocator = By.id("username");
    String expectedTitleOfPage = "Secure Area";
    String expectedSuccessMessage = "You logged into a secure area!";



    public SecureAreaPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getActualTitleOfPage() {
        return driver.findElement(titleLocator).getText();
    }

    public String getActualSuccessMessage() {
        return driver.findElement(flashMessageLocator).getText();
    }

    public String getActualLoggedInUser() {
        return driver.findElement(loggedInUserLocator).getText();
    }

    public String getExpectedTitleOfPage() {
        return expectedTitleOfPage;
    }

    public String getExpectedSuccessMessage() {
        return expectedSuccessMessage;
    }
}
