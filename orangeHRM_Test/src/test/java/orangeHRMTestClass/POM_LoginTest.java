package orangeHRMTestClass;
import orangeHRMPageClass.POM_LoginPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class POM_LoginTest {
    String BaseURL = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
    WebDriver TestClassDriver;

    @BeforeTest
    public void BeforeTestMethod(){
        TestClassDriver = new ChromeDriver();
        TestClassDriver.manage().window().maximize();
        TestClassDriver.get(BaseURL);
    }

    @Test(priority = 1)
    public void verifyOrangeHRMPageTitle() throws InterruptedException{
        POM_LoginPage OrangeHRM_Login = new POM_LoginPage(TestClassDriver);
        boolean status = OrangeHRM_Login.verifyPageTitle();
        if(status){
            System.out.println("Page Title Verification: Success");
        }
        else {
            System.out.println("Page Title Verification: Fail");
        }
    }
    @Test(priority = 2)
    public void OrangeHRM_Login() throws InterruptedException{
        Thread.sleep(5000);
        POM_LoginPage OrangeHRM_Login = new POM_LoginPage(TestClassDriver);
        OrangeHRM_Login.verifyLoginWithValidUserNameAndPassword("Admin", "admin123");
        Thread.sleep(5000);
        OrangeHRM_Login.clickLoginButton();
    }

    @Test(priority = 3)
    public void verifyOrangeHRM_InvalidLogin() throws InterruptedException {
        TestClassDriver.navigate().to(BaseURL);
        Thread.sleep(5000);
        POM_LoginPage OrangeHRM_Login = new POM_LoginPage(TestClassDriver);

        OrangeHRM_Login.verifyLoginWithInvalidUserName("Sarun", "admin123");
        Thread.sleep(2000);
        OrangeHRM_Login.clickLoginButton();

        boolean status = OrangeHRM_Login.getErrorMessage();

        if (status) {
            System.out.println("Invalid User credentials displayed.");
        } else {
            System.out.println("Invalid User credentials not displayed");
        }
    }

}
