package pages.LoginForm;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class FormAuthenticationPage {
WebDriver driver;

    By titleLocator = By.tagName("h2");
    By flashMessageLocator = By.id("flash");
    By usernameLocator = By.id("username");
    By passwordLocator = By.id("password");
    By loginButtonLocator = By.cssSelector("button[type='submit']");
    String expectedTitleOfPage = "Login Page";
    String expectedErrorMessageForUsername = "Your username is invalid!";
    String getExpectedErrorMessageForPassword = "Your password is invalid!";


    public  FormAuthenticationPage(WebDriver driver){
        this.driver = driver;
    }

public String getActualTitleOfPage(){
    WebElement titleOfPage = driver.findElement(titleLocator);
    return titleOfPage.getText();
}

public String getExpectedTitleOfPage(){
    return expectedTitleOfPage;
}

public String getActualErrorMessage(){
    WebElement flashMessage = driver.findElement(flashMessageLocator);

    return flashMessage.getText();
}

public String getExpectedErrorMessageForUsername(){
    return expectedErrorMessageForUsername;
}

public String getExpectedErrorMessageForPassword(){
    return getExpectedErrorMessageForPassword;
}

public void enterUsername(String username){
    WebElement usernameField = driver.findElement(usernameLocator);
    usernameField.sendKeys(username);
}

public void enterPassword(String password){
    WebElement passwordField = driver.findElement(passwordLocator);
    passwordField.sendKeys(password);
}

public SecureAreaPage clickLoginButton(){
    WebElement loginButton = driver.findElement(loginButtonLocator);
    loginButton.click();
    return new SecureAreaPage(driver);
}

public void loginBy(String username , String password){
    driver.findElement(usernameLocator).sendKeys(username);
    driver.findElement(passwordLocator).sendKeys(password);
    clickLoginButton();
}



}
