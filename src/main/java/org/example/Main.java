package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;


public class Main {
// eight Locators: id, name, class name, tag name, link text, partial link text, xpath, css selector
    // id -> By.id(); -> #
    // name -> By.name();
    // class name -> By.className(); -> .
    // tag name -> By.tagName(); -> tag name
    // link text -> By.linkText(); -> link text
    // partial link text -> By.partialLinkText(); -> partial link text
    // xpath -> By.xpath(); -> //tagname[@attribute='value']
    // css selector -> By.cssSelector(); -> #id, .class, tagname

    public static void main(String[] args) {

        WebDriver driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.google.com");
       String titleOfGoogle = driver.getTitle();
       String urlOfGoogle = driver.getCurrentUrl();
       System.out.println("Title of Google: " + titleOfGoogle);
       System.out.println("URL of Google: " + urlOfGoogle);


        driver.navigate().to("https://www.saucedemo.com/");
        String titleOfSauceDemo = driver.getTitle();
        String urlOfSauceDemo = driver.getCurrentUrl();
        System.out.println("Title of SauceDemo: " + titleOfSauceDemo);
        System.out.println("URL of SauceDemo: " + urlOfSauceDemo);

/*        WebElement usernameTextField = driver.findElement(By.id("user-name"));
        usernameTextField.sendKeys("standard_user");*/

        driver.findElement(By.id("user-name")).sendKeys("standard_user");



        WebElement passwordTextField = driver.findElement(By.id("password"));
        passwordTextField.sendKeys("secret_sauce");

        driver.findElement(By.id("password")).sendKeys("secret_sauce");

/*        WebElement loginButton = driver.findElement(By.id("login-button"));
        loginButton.click();*/

        driver.findElement(By.id("login-button")).click();








//        driver.navigate().back();
//        driver.navigate().forward();
//        driver.quit();





    }





    }