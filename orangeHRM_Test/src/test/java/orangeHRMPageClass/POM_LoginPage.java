package orangeHRMPageClass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.Objects;

import static orangeHRMLocators.orangeHRM_Locators.*;
import static utils.orangeHRMConstants.INVALID_CREDENTIALS_MESSAGE;
import static utils.orangeHRMConstants.LOGIN_PAGE_TITLE;

public class POM_LoginPage {

    WebDriver pageClassWebDriver;

    public POM_LoginPage(WebDriver TestClassParameterDriver) {
        this.pageClassWebDriver = TestClassParameterDriver;
    }

    // ---------- Login Actions ----------

    public void verifyLoginWithValidUserNameAndPassword(String Txtusername, String Txtpassword) {
        pageClassWebDriver.findElement(username).clear();
        pageClassWebDriver.findElement(username).sendKeys(Txtusername);
        pageClassWebDriver.findElement(password).clear();
        pageClassWebDriver.findElement(password).sendKeys(Txtpassword);
    }

    public void verifyLoginWithInvalidUserNameValidPassword(String InvalidUsername, String ValidPassword) {
        pageClassWebDriver.findElement(username).clear();
        pageClassWebDriver.findElement(username).sendKeys(InvalidUsername);
        pageClassWebDriver.findElement(password).clear();
        pageClassWebDriver.findElement(password).sendKeys(ValidPassword);
    }

    public void verifyLoginWithValidUsernameAndInvalidPassword(String ValidUsername, String InvalidPassword) {
        pageClassWebDriver.findElement(username).clear();
        pageClassWebDriver.findElement(username).sendKeys(ValidUsername);
        pageClassWebDriver.findElement(password).clear();
        pageClassWebDriver.findElement(password).sendKeys(InvalidPassword);
    }

    public void clickLoginButton() {
        pageClassWebDriver.findElement(loginButton).click();
    }

    // ---------- Verifications ----------

    // Page title verification (NO assertion inside page)
    public boolean verifyPageTitle() {
        return Objects.equals(pageClassWebDriver.getTitle(), LOGIN_PAGE_TITLE);
    }

    // Invalid credentials error message
    public boolean getErrorMessage() {
        try {
            WebDriverWait wait = new WebDriverWait(pageClassWebDriver, Duration.ofSeconds(5));
            WebElement errorMsg = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(invalidError)
            );
            String actualErrorMessage = errorMsg.getText();
            return actualErrorMessage.equals(INVALID_CREDENTIALS_MESSAGE);
        } catch (Exception e) {
            return false;
        }
    }

    public boolean verifyLoginSuccess() {
        try {
            WebDriverWait wait = new WebDriverWait(pageClassWebDriver, Duration.ofSeconds(10));
            return wait.until(
                    ExpectedConditions.urlContains("dashboard")
            );
        } catch (Exception e) {
            return false;
        }
    }

}
