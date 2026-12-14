package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;
import java.util.Scanner;

public class LoginFeature {
   /* public static void main(String[] args) {
        WebDriver driver = new FirefoxDriver();
        try{
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/");
        WebElement formAuth = driver.findElement(By.linkText("Form Authentication"));
        formAuth.click();
*//*            if (driver.getCurrentUrl().contains("login")){
                System.out.println("Form Authentication Page opened successfully");
            }*/
    /*

            Assert.assertTrue(driver.getCurrentUrl().contains("login"));

        List<WebElement> inputs =driver.findElements(By.tagName("input"));
        System.out.println("Number of input fields: " + inputs.size());
        for(WebElement element : inputs){
            System.out.println(element.getAttribute("type"));
        }


//        WebElement username = driver.findElement(By.id("username"));
        WebElement username = driver.findElement(By.cssSelector("#username"));
//        WebElement password = driver.findElement(By.id("password"));
            WebElement password = driver.findElement(By.xpath("//input[@type='password']"));
//            WebElement loginButton = driver.findElement(By.className("radius"));
//            WebElement loginButton = driver.findElement(By.cssSelector(".radius"));
            WebElement loginButton = driver.findElement(By.xpath("//i[@class='fa fa-2x fa-sign-in']"));
        System.out.println("LoginButton text : "+ loginButton.getText());
        System.out.println("Username tag : "+ username.getTagName());
        System.out.println("Username type : "+ username.getAttribute("type"));
        username.sendKeys("tomsmith");
        password.sendKeys("SuperSecretPassword!");
        loginButton.click();
*//*        if (driver.getCurrentUrl().contains("secure")){
            System.out.println("Login Passed");
        }*/
    /*
        Assert.assertTrue(driver.getCurrentUrl().contains("secure"));

        String expectedSuccessMessage = "You logged into a secure area!";
        String actualSuccessMessage = driver.findElement(By.id("flash")).getText();

*//*        if (actualSuccessMessage.contains(expectedSuccessMessage)){
            System.out.println("Success message matched!");
        } else {
            System.out.println("Success message did not match!");
            System.out.println("Expected: " + expectedSuccessMessage);
            System.out.println("Actual: " + actualSuccessMessage);
        }
        Assert.assertEquals(actualSuccessMessage , expectedSuccessMessage);*/
    /*
        Assert.assertTrue(actualSuccessMessage.contains(expectedSuccessMessage));




//        WebElement logoutButton = driver.findElement(By.className("button secondary radius"));
//            WebElement logoutButton = driver.findElement(By.cssSelector("i[class='icon-2x icon-signout']"));
//            WebElement logoutButton = driver.findElement(By.cssSelector(".icon-2x.icon-signout"));
            WebElement logoutButton = driver.findElement(By.cssSelector(".icon-signout"));
        logoutButton.click();



        } finally {
            driver.quit();
        }
    }*/



    @Test
    public void testValidLogin(){
        WebDriver driver = new EdgeDriver();

            driver.get("https://the-internet.herokuapp.com/");
            WebElement formAuth = driver.findElement(By.linkText("Form Authentication"));
            formAuth.click();
            Assert.assertTrue(driver.getCurrentUrl().contains("login"));

            WebElement username = driver.findElement(By.cssSelector("#username"));
            WebElement password = driver.findElement(By.xpath("//input[@type='password']"));
            WebElement loginButton = driver.findElement(By.xpath("//i[@class='fa fa-2x fa-sign-in']"));
            username.sendKeys("tomsmith");
            password.sendKeys("SuperSecretPassword!");
            loginButton.click();
            Assert.assertTrue(driver.getCurrentUrl().contains("secure"));

            String expectedSuccessMessage = "You logged into a secure area!";
            String actualSuccessMessage = driver.findElement(By.id("flash")).getText();
            Assert.assertTrue(actualSuccessMessage.contains(expectedSuccessMessage));

            WebElement logoutButton = driver.findElement(By.cssSelector(".icon-signout"));
            logoutButton.click();

            driver.quit();
    }
    @Test
    public void testInvalidUsername(){
        WebDriver driver = new EdgeDriver();

            driver.get("https://the-internet.herokuapp.com/");
            WebElement formAuth = driver.findElement(By.linkText("Form Authentication"));
            formAuth.click();
            Assert.assertTrue(driver.getCurrentUrl().contains("login"));

            WebElement username = driver.findElement(By.cssSelector("#username"));
            WebElement password = driver.findElement(By.xpath("//input[@type='password']"));
            WebElement loginButton = driver.findElement(By.xpath("//i[@class='fa fa-2x fa-sign-in']"));
            username.sendKeys("invalidusername");
            password.sendKeys("SuperSecretPassword!");
            loginButton.click();
            Assert.assertTrue(driver.getCurrentUrl().contains("login"));

            String expectedErrorMessage = "Your username is invalid!";
            String actualErrorMessage = driver.findElement(By.id("flash")).getText();
            Assert.assertTrue(actualErrorMessage.contains(expectedErrorMessage));

            driver.quit();
    }
    @Test
    public void testInvalidPassword(){
        WebDriver driver = new EdgeDriver();

            driver.get("https://the-internet.herokuapp.com/");
            WebElement formAuth = driver.findElement(By.linkText("Form Authentication"));
            formAuth.click();
            Assert.assertTrue(driver.getCurrentUrl().contains("login"));

            WebElement username = driver.findElement(By.cssSelector("#username"));
            WebElement password = driver.findElement(By.xpath("//input[@type='password']"));
            WebElement loginButton = driver.findElement(By.xpath("//i[@class='fa fa-2x fa-sign-in']"));
            username.sendKeys("tomsmith");
            password.sendKeys("invalidpassword");
            loginButton.click();
            Assert.assertTrue(driver.getCurrentUrl().contains("login"));

            String expectedErrorMessage = "Your password is invalid!";
            String actualErrorMessage = driver.findElement(By.id("flash")).getText();
            Assert.assertTrue(actualErrorMessage.contains(expectedErrorMessage));

            driver.quit();
    }


}
