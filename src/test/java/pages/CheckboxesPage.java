package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckboxesPage {
    WebDriver driver;
    By checkbox1Locator = By.xpath("//input[@type='checkbox'][1]");
    By checkbox2Locator = By.xpath("//input[@type='checkbox'][2]");
    public CheckboxesPage(WebDriver driver){
        this.driver = driver;
    }


    public void selectCheckbox1(){
        driver.findElement(checkbox1Locator).click();
    }

    public void selectCheckbox2(){
        driver.findElement(checkbox2Locator).click();
    }


    public boolean isCheckbox1Selected(){
        return driver.findElement(checkbox1Locator).isSelected();
    }

    public boolean isCheckbox2Selected(){
        return driver.findElement(checkbox2Locator).isSelected();
    }


}
