package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class DropdownPage {
    WebDriver driver;
    By dropdownLocator = By.id("dropdown");

    public DropdownPage(WebDriver driver) {
        this.driver = driver;
    }


    public void selectByText(String text){
        Select dropdown = new Select(driver.findElement(dropdownLocator));
        dropdown.selectByVisibleText(text);
    }

    public void selectByValue(String value){
        Select dropdown = new Select(driver.findElement(dropdownLocator));
        dropdown.selectByValue(value);
    }

    public void selectByIndex(int index){
        Select dropdown = new Select(driver.findElement(dropdownLocator));
        dropdown.selectByIndex(index);
    }

    public String getSelectedOption(){
        Select dropdown = new Select(driver.findElement(dropdownLocator));
        return  dropdown.getFirstSelectedOption().getText();
    }
}
