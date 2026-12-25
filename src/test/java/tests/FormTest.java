package tests;

import baseTest.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;


public class FormTest extends BaseTest {
   @Test
    public void testValidLogin()  {
        formAuthenticationPage = homePage.clickFormAuthLink();
        Assert.assertTrue(formAuthenticationPage.getActualTitleOfPage().contains(formAuthenticationPage.getExpectedTitleOfPage()));
        formAuthenticationPage.enterUsername("tomsmith");
        formAuthenticationPage.enterPassword("SuperSecretPassword!");
        secureAreaPage =formAuthenticationPage.clickLoginButton();
        Assert.assertTrue(secureAreaPage.getActualTitleOfPage().contains(secureAreaPage.getExpectedTitleOfPage()));
        Assert.assertTrue(secureAreaPage.getActualSuccessMessage().contains(secureAreaPage.getExpectedSuccessMessage()));
        Assert.assertTrue(secureAreaPage.getActualLoggedInUser().contains("tomsmith"));
    }

    @Test
    public void testInvalidLoginUsername(){
       formAuthenticationPage = homePage.clickFormAuthLink();
        Assert.assertTrue(formAuthenticationPage.getActualTitleOfPage().contains(formAuthenticationPage.getExpectedTitleOfPage()));
        formAuthenticationPage.enterUsername("invalidusername");
        formAuthenticationPage.enterPassword("SuperSecretPassword!");
        formAuthenticationPage.clickLoginButton();
        Assert.assertTrue(formAuthenticationPage.getActualErrorMessage().contains(formAuthenticationPage.getExpectedErrorMessageForUsername()));

    }
}
