package tests;

import baseTest.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class DynamicControlsTest extends BaseTest {
    @Test
    public void testDynamicControlsCheckbox(){
        dynamicControls = homePage.clickDynamicControlsLink();
        Assert.assertTrue(dynamicControls.isCheckboxPresent());
        dynamicControls.clickCheckbox();
        Assert.assertTrue(dynamicControls.isCheckboxSelected());
        dynamicControls.clickRemoveButton();
        Assert.assertEquals(dynamicControls.getMessage(), "It's gone!");
        Assert.assertFalse(dynamicControls.isCheckboxPresent());
        dynamicControls.clickAddButton();
        Assert.assertEquals(dynamicControls.getMessage(), "It's back!");
        Assert.assertTrue(dynamicControls.isCheckboxPresent());
    }


    @Test
    public void testDynamicControlsInput(){
        dynamicControls = homePage.clickDynamicControlsLink();
        Assert.assertFalse(dynamicControls.isFieldEnabled());
        dynamicControls.clickEnableButton();
        Assert.assertEquals(dynamicControls.getMessage(), "It's enabled!");
        Assert.assertTrue(dynamicControls.isFieldEnabled());
        dynamicControls.enterText("Hello Helal");
        Assert.assertEquals(dynamicControls.getInputValue() , "Hello Helal");
        dynamicControls.clickDisableButton();
        Assert.assertEquals(dynamicControls.getMessage(), "It's disabled!");
        Assert.assertFalse(dynamicControls.isFieldEnabled());
    }
}
