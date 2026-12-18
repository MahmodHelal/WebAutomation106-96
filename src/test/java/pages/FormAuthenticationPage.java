package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class FormAuthenticationPage {
WebDriver driver;
public  FormAuthenticationPage(WebDriver driver){
    this.driver = driver;
}

String expectedTitleOfPage = "Login Page";
String expectedErrorMessageForUsername = "Your username is invalid!";
String getExpectedErrorMessageForPassword = "Your password is invalid!";


public String getActualTitleOfPage(){
    WebElement titleOfPage = driver.findElement(By.tagName("h2"));
    return titleOfPage.getText();
}

public String getExpectedTitleOfPage(){
    return expectedTitleOfPage;
}

public String getActualErrorMessage(){
    WebElement flashMessage = driver.findElement(By.id("flash"));

    return flashMessage.getText();
}

public String getExpectedErrorMessageForUsername(){
    return expectedErrorMessageForUsername;
}

public String getExpectedErrorMessageForPassword(){
    return getExpectedErrorMessageForPassword;
}

public void enterUsername(String username){
    WebElement usernameField = driver.findElement(By.id("username"));
    usernameField.sendKeys(username);
}

public void enterPassword(String password){
    WebElement passwordField = driver.findElement(By.id("password"));
    passwordField.sendKeys(password);
}

public void clickLoginButton(){
    WebElement loginButton = driver.findElement(By.cssSelector("button[type='submit']"));
    loginButton.click();
}



}
