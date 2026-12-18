package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.security.PublicKey;

public class HomePage {
    WebDriver driver;


    public HomePage(WebDriver driver){
        this.driver = driver;
    }



    public FormAuthenticationPage clickFormAuthLink() {
        WebElement formAuthLink = driver.findElement(By.linkText("Form Authentication"));

        formAuthLink.click();
        return new FormAuthenticationPage(driver);
    }


    public String getName(){


        return new String("Helal");
    }


    public int getAge(){
        return 25;
    }
}
