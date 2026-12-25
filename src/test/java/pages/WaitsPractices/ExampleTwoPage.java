package pages.WaitsPractices;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ExampleTwoPage {
    WebDriver driver;

    By startLocator  = By.cssSelector("#start > button");
    By finishTextLocator = By.xpath("//div[@id='finish']/h4");
    String expectedFinishText = "Hello World!";
    WebDriverWait wait;

    public ExampleTwoPage(WebDriver driver){
        this.driver = driver;
        wait = new WebDriverWait(driver ,  Duration.ofSeconds(10));
    }

    public void clickStartButton(){
        wait.until(ExpectedConditions.elementToBeClickable(startLocator)).click();
    }

    public String getActualFinishText(){

         return wait.until(ExpectedConditions.presenceOfElementLocated(finishTextLocator)).getText();

    }

    public String getExpectedFinishText() {
        return expectedFinishText;
    }
}
