package tests;

import baseTest.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CheckboxesTest extends BaseTest {
    @Test(groups = "sanity")
    public void testDefaultStateOfCheckboxes(){
        checkboxesPage =homePage.clickCheckboxesLink();
        Assert.assertFalse(checkboxesPage.isCheckbox1Selected());
        Assert.assertTrue(checkboxesPage.isCheckbox2Selected());
    }

    @Test(groups = "smoke")
    public void testSelectingCheckboxes(){
        checkboxesPage =homePage.clickCheckboxesLink();
        checkboxesPage.selectCheckbox1();
        Assert.assertTrue(checkboxesPage.isCheckbox1Selected());
        Assert.assertTrue(checkboxesPage.isCheckbox2Selected());
    }

    @Test(groups = "regression")
    public void testDeselectingCheckboxes(){
        checkboxesPage =homePage.clickCheckboxesLink();
        checkboxesPage.selectCheckbox2();
        Assert.assertFalse(checkboxesPage.isCheckbox1Selected());
        Assert.assertFalse(checkboxesPage.isCheckbox2Selected());
    }

}
