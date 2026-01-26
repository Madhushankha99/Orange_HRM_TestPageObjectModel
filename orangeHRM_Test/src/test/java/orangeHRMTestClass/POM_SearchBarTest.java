package orangeHRMTestClass;

import jdk.jfr.Description;
import orangeHRMPageClass.POM_SearchBarPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;
import org.testng.asserts.SoftAssert;


import static utils.orangeHRMConstants.*;

public class POM_SearchBarTest {

    WebDriver driver;
    POM_SearchBarPage searchBarPage;

    @BeforeClass
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get(utils.configReader.getBaseUrl());

        searchBarPage = new POM_SearchBarPage(driver);
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }

    @Test(priority = 1)
    @Description("Verify Admin search in OrangeHRM")
    public void searchAdmin() throws InterruptedException {
        SoftAssert softAssert = new SoftAssert();

        // Login
        searchBarPage.verifyLoginPageTitle();
        searchBarPage.loginToOrangeHRM(VALID_USERNAME, VALID_PASSWORD);

        // Search Admin
        boolean adminDisplayed = searchBarPage.searchAdmin(ADMIN);
        softAssert.assertTrue(adminDisplayed, "Admin search FAILED");

        // Print success message if admin is displayed
        if (adminDisplayed) {
            System.out.println("Admin search displayed successfully.");
        }

        softAssert.assertAll();
    }


    @Test(priority = 2)
    @Description("Verify PIM search in OrangeHRM")
    public void searchPIM() throws InterruptedException {
        SoftAssert softAssert = new SoftAssert();

        // Perform PIM search
        boolean pimDisplayed = searchBarPage.searchPIM(PIM);

        // Soft assertion
        softAssert.assertTrue(pimDisplayed, "PIM search FAILED");

        // Print success message if PIM is displayed
        if (pimDisplayed) {
            System.out.println("PIM search displayed successfully.");
        }

        // Trigger SoftAssert evaluation
        softAssert.assertAll();
    }

}
