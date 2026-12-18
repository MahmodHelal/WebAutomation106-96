package tests;

import baseTest.BaseTest;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.FormAuthenticationPage;
import pages.HomePage;

public class FormTest extends BaseTest {
   @Test
    public void testValidLogin()  {
        formAuthenticationPage = homePage.clickFormAuthLink();
        Assert.assertTrue(formAuthenticationPage.getActualTitleOfPage().contains(formAuthenticationPage.getExpectedTitleOfPage()));
        formAuthenticationPage.enterUsername("tomsmith");
        formAuthenticationPage.enterPassword("SuperSecretPassword!");
        formAuthenticationPage.clickLoginButton();
    }

    @Test
    public void testInvalidLoginUsername(){
        homePage.clickFormAuthLink();
        Assert.assertTrue(formAuthenticationPage.getActualTitleOfPage().contains(formAuthenticationPage.getExpectedTitleOfPage()));
        formAuthenticationPage.enterUsername("invalidusername");
        formAuthenticationPage.enterPassword("SuperSecretPassword!");
        formAuthenticationPage.clickLoginButton();
        Assert.assertTrue(formAuthenticationPage.getActualErrorMessage().contains(formAuthenticationPage.getExpectedErrorMessageForUsername()));

    }
}
