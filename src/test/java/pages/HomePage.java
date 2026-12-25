package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import pages.LoginForm.FormAuthenticationPage;
import pages.WaitsPractices.DynamicControls;
import pages.WaitsPractices.DynamicLoadingPage;

public class HomePage {
    WebDriver driver;
    By formAuthLinkLocator = By.linkText("Form Authentication");
    By dropdownLinkLocator = By.linkText("Dropdown");
    By checkBoxLinkLocator = By.linkText("Checkboxes");
    By dynamicLoadingLinkLocator = By.linkText("Dynamic Loading");
    By dynamicControlsLinkLocator = By.linkText("Dynamic Controls");


    public HomePage(WebDriver driver){
        this.driver = driver;
    }



    public FormAuthenticationPage clickFormAuthLink() {
        WebElement formAuthLink = driver.findElement(By.linkText("Form Authentication"));

        formAuthLink.click();
        return new FormAuthenticationPage(driver);
    }

    private void clickElement(By Locator){
        driver.findElement(Locator).click();
    }
    public DropdownPage clickDropdownLink(){
//        driver.findElement(dropdownLinkLocator).click();
        clickElement(dropdownLinkLocator);
        return new DropdownPage(driver);
    }
    public CheckboxesPage clickCheckboxesLink(){
        driver.findElement(checkBoxLinkLocator).click();
        return new CheckboxesPage(driver);
    }

    public DynamicLoadingPage clickDynamicLoadingLink(){
        driver.findElement(dynamicLoadingLinkLocator).click();
        return new DynamicLoadingPage(driver);
    }

    public DynamicControls clickDynamicControlsLink(){
        clickElement(dynamicControlsLinkLocator);
        return new DynamicControls(driver);
    }
}
