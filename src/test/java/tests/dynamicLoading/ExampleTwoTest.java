package tests.dynamicLoading;

import baseTest.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.WaitsPractices.ExampleTwoPage;

public class ExampleTwoTest extends BaseTest {
    ExampleTwoPage exampleTwoPage;
    @Test(groups = "smoke")
    public void testExampleTwo() {
        dynamicLoadingPage = homePage.clickDynamicLoadingLink();
        exampleTwoPage = dynamicLoadingPage.clickExampleTwo();
        exampleTwoPage.clickStartButton();
        Assert.assertTrue(exampleTwoPage.getActualFinishText().contains(exampleTwoPage.getExpectedFinishText()), "Finish text does not match expected value");
    }
}
