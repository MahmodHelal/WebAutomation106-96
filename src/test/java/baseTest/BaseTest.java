package baseTest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import pages.CheckboxesPage;
import pages.DropdownPage;
import pages.LoginForm.FormAuthenticationPage;
import pages.HomePage;
import pages.LoginForm.SecureAreaPage;
import pages.WaitsPractices.DynamicControls;
import pages.WaitsPractices.DynamicLoadingPage;

import java.time.Duration;

public class BaseTest {
    protected WebDriver driver;
    protected HomePage homePage;
    protected FormAuthenticationPage formAuthenticationPage;
    protected SecureAreaPage secureAreaPage;
    protected DropdownPage dropdownPage;
    protected CheckboxesPage checkboxesPage;
    protected DynamicLoadingPage dynamicLoadingPage;
    protected DynamicControls dynamicControls;

    @BeforeClass(alwaysRun = true)
    public void setUp(){
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));


    }

    @BeforeMethod(alwaysRun = true)
    public void goToHomePage(){
        driver.get("https://the-internet.herokuapp.com/");
        homePage = new HomePage(driver);
    }


    @AfterClass(alwaysRun = true)
    public void tearDown(){
        driver.quit();

    }
}
