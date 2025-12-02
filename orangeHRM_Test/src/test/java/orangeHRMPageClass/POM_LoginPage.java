package orangeHRMPageClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class POM_LoginPage {
    By username = By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[1]/div/div[2]/input");
    By password = By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[2]/div/div[2]/input");
    By loginButton = By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button");
    By invalidError =By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/div/div[1]/div[1]/p");

    WebDriver pageClassWebDriver;

    String expectedTitle = "OrangeHRM";
    String expectedErrorMessage = "Invalid credentials";

    public POM_LoginPage(WebDriver TestClassParameterDriver){
        this.pageClassWebDriver=TestClassParameterDriver;
    }

    public void verifyLoginWithValidUserNameAndPassword(String Txtusername, String Txtpassword){
        pageClassWebDriver.findElement(username).sendKeys(Txtusername);
        pageClassWebDriver.findElement(password).sendKeys(Txtpassword);
    }

    public void verifyLoginWithInvalidUserName(String InvalidUsername, String ValidPassword){
        pageClassWebDriver.findElement(username).sendKeys(InvalidUsername);
        pageClassWebDriver.findElement(password).sendKeys(ValidPassword);
    }
    public void clickLoginButton(){
        pageClassWebDriver.findElement(loginButton).click();
    }

    public boolean verifyPageTitle(){
        Assert.assertEquals(expectedTitle, pageClassWebDriver.getTitle());
        return true;
    }

    public boolean getErrorMessage() {
        WebDriverWait wait = new WebDriverWait(pageClassWebDriver, Duration.ofSeconds(5));
        WebElement errorMsg = wait.until(
                ExpectedConditions.visibilityOfElementLocated(invalidError)
        );
        String actualErrorMessage = errorMsg.getText();
        return actualErrorMessage.equals(expectedErrorMessage);
    }
}
