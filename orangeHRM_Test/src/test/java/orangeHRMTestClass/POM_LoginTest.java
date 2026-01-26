package orangeHRMTestClass;

import jdk.jfr.Description;
import orangeHRMPageClass.POM_LoginPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import utils.configReader;

import static utils.orangeHRMConstants.*;

public class POM_LoginTest {

    WebDriver TestClassDriver;

    @BeforeTest
    public void BeforeTestMethod() {
        TestClassDriver = new ChromeDriver();
        TestClassDriver.manage().window().maximize();
        TestClassDriver.get(configReader.getBaseUrl());
    }

    @AfterClass
    public void tearDown() {
        TestClassDriver.quit();
    }

    @Test(priority = 1)
    @Description("TC-OHRM-001 - Verify the OrangeHRM page title")
    public void verifyOrangeHRMPageTitle() {

        SoftAssert softAssert = new SoftAssert();

        POM_LoginPage OrangeHRM_Login = new POM_LoginPage(TestClassDriver);
        boolean status = OrangeHRM_Login.verifyPageTitle();

        // Assertion
        softAssert.assertTrue(status, "OrangeHRM page title verification FAILED");

        // Success message
        if (status) {
            System.out.println("Page title is displayed successfully");
        }

        softAssert.assertAll();
    }


    @Test(priority = 4)
    @Description("Verify Orange HRM with valid username and password")
    public void OrangeHRM_Login() throws InterruptedException {

        SoftAssert softAssert = new SoftAssert();

        Thread.sleep(5000); // Ideally replace with WebDriverWait for stability

        POM_LoginPage OrangeHRM_Login = new POM_LoginPage(TestClassDriver);

        // Enter valid username and password
        OrangeHRM_Login.verifyLoginWithValidUserNameAndPassword(VALID_USERNAME, VALID_PASSWORD);

        // Click login button
        OrangeHRM_Login.clickLoginButton();

        // Verify login success
        boolean status = OrangeHRM_Login.verifyLoginSuccess();
        softAssert.assertTrue(status, "Valid login FAILED");

        // Print success message
        if (status) {
            System.out.println("Login successful: User has logged in successfully.");
        }

        // Trigger SoftAssert results
        softAssert.assertAll();
    }

    @Test(priority = 3)
    @Description("TC-OHRM-003 - Verify Orange HRM with invalid username")
    public void verifyOrangeHRM_WithInvalidUsername() throws InterruptedException {

        SoftAssert softAssert = new SoftAssert();

        // Navigate to login page
        TestClassDriver.navigate().to(configReader.getBaseUrl());
        Thread.sleep(5000); // Ideally replace with WebDriverWait

        POM_LoginPage OrangeHRM_Login = new POM_LoginPage(TestClassDriver);

        // Enter invalid username and valid password
        OrangeHRM_Login.verifyLoginWithInvalidUserNameValidPassword(INVALID_USERNAME, VALID_PASSWORD);

        // Click login
        OrangeHRM_Login.clickLoginButton();

        // Verify error message
        boolean status = OrangeHRM_Login.getErrorMessage();
        softAssert.assertTrue(status, "Error message NOT displayed for invalid username");

        // Print success message if error message displayed
        if (status) {
            System.out.println("Invalid username error message displayed successfully.");
        }

        // Trigger SoftAssert evaluation
        softAssert.assertAll();
    }


    @Test(priority = 2)
    @Description("TC-OHRM-002 - Verify Orange HRM with invalid password")
    public void verifyOrangeHRM_WithInvalidPassword() throws InterruptedException {

        SoftAssert softAssert = new SoftAssert();

        // Navigate to login page
        TestClassDriver.navigate().to(configReader.getBaseUrl());
        Thread.sleep(5000); // Ideally replace with WebDriverWait

        POM_LoginPage OrangeHRM_Login = new POM_LoginPage(TestClassDriver);

        // Enter valid username and invalid password
        OrangeHRM_Login.verifyLoginWithValidUsernameAndInvalidPassword(VALID_USERNAME, INVALID_PASSWORD);

        // Click login
        OrangeHRM_Login.clickLoginButton();

        // Verify error message
        boolean status = OrangeHRM_Login.getErrorMessage();
        softAssert.assertTrue(status, "Error message NOT displayed for invalid password");

        // Print success message if error message displayed
        if (status) {
            System.out.println("Invalid password error message displayed successfully.");
        }

        // Trigger SoftAssert evaluation
        softAssert.assertAll();
    }

}
