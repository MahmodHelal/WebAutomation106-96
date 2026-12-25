package pages.WaitsPractices;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class DynamicControls {
    WebDriver driver;
    WebDriverWait wait;

    By checkboxLocator = By.cssSelector("#checkbox-example  input");
    By removeButtonLocator = By.xpath("//button[text()='Remove']");
    By addButtonLocator = By.xpath("//button[text()='Add']");
    By enableButtonLocator = By.xpath("//button[text()='Enable']");
    By disableButtonLocator = By.xpath("//button[text()='Disable']");
    By messageLocator = By.id("message");
    By inputFieldLocator = By.xpath("//input[@type='text']");

    public DynamicControls(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public boolean isCheckboxPresent(){
         return driver.findElements(checkboxLocator).size() > 0;
    }
    public void clickCheckbox(){
        driver.findElement(checkboxLocator).click();
    }
    public boolean isCheckboxSelected(){
        return driver.findElement(checkboxLocator).isSelected();
    }
    public void clickRemoveButton(){
        wait.until(ExpectedConditions.elementToBeClickable(removeButtonLocator)).click();
        wait.until(ExpectedConditions.invisibilityOfElementLocated(checkboxLocator));
    }
    public void clickAddButton(){
        wait.until(ExpectedConditions.elementToBeClickable(addButtonLocator)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(checkboxLocator));
    }
    public boolean isFieldEnabled(){
        return driver.findElement(inputFieldLocator).isEnabled();
    }
    public void clickEnableButton(){
        wait.until(ExpectedConditions.elementToBeClickable(enableButtonLocator)).click();
        wait.until(ExpectedConditions.elementToBeClickable(inputFieldLocator));
    }
    public void clickDisableButton(){
        wait.until(ExpectedConditions.elementToBeClickable(disableButtonLocator)).click();
        wait.until(ExpectedConditions.not(ExpectedConditions.elementToBeClickable(inputFieldLocator)));
    }
    public void enterText(String text){
        driver.findElement(inputFieldLocator).sendKeys(text);
    }
    public String getMessage(){
        return driver.findElement(messageLocator).getText();
    }
    public String getInputValue(){
        return driver.findElement(inputFieldLocator).getAttribute("value");
    }








}
