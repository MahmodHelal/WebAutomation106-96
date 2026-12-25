package tests.dynamicLoading;

import baseTest.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.WaitsPractices.ExampleOnePage;

public class ExampleOneTest extends BaseTest {
    ExampleOnePage exampleOnePage;
    @Test(groups = "smoke")
    public void testExampleOne() {
     dynamicLoadingPage = homePage.clickDynamicLoadingLink();
     exampleOnePage = dynamicLoadingPage.clickExampleOne();
     exampleOnePage.clickStartButton();
        Assert.assertEquals(exampleOnePage.getActualFinishText(), exampleOnePage.getExpectedFinishText(), "Finish text does not match expected value");
    }
}
// implicit wait vs explicit wait
//implicit wait - waits for a certain amount of time before throwing an exception
//explicit wait - waits for a certain condition to be met before throwing an exception