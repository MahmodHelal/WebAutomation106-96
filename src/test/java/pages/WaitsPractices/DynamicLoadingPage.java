package pages.WaitsPractices;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DynamicLoadingPage {
    WebDriver driver;
    By example1Locator = By.partialLinkText("Example 1:");
    By example2Locator = By.partialLinkText("Example 2:");



    public DynamicLoadingPage(WebDriver driver) {
        this.driver = driver;
    }


    public ExampleOnePage clickExampleOne(){
        driver.findElement(example1Locator).click();
        return new ExampleOnePage(driver);
    }

    public ExampleTwoPage clickExampleTwo(){
        driver.findElement(example2Locator).click();
        return new ExampleTwoPage(driver);
    }
}
