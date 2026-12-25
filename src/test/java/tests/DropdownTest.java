package tests;

import baseTest.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DropdownTest extends BaseTest {
    @Test
    public void validateDropdown(){
     dropdownPage=homePage.clickDropdownLink();
     dropdownPage.selectByText("Option 1");
     Assert.assertTrue(dropdownPage.getSelectedOption().contains("Option 1"));
     dropdownPage.selectByText("Option 2");
     Assert.assertTrue(dropdownPage.getSelectedOption().contains("Option 2"));
     dropdownPage.selectByValue("1");
     Assert.assertTrue(dropdownPage.getSelectedOption().contains("Option 1"));
     dropdownPage.selectByValue("2");
     Assert.assertTrue(dropdownPage.getSelectedOption().contains("Option 2"));
     dropdownPage.selectByIndex(1);
     Assert.assertTrue(dropdownPage.getSelectedOption().contains("Option 1"));
     dropdownPage.selectByIndex(2);
     Assert.assertTrue(dropdownPage.getSelectedOption().contains("Option 2"));

    }
}
