package orangeHRMPageClass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static orangeHRMLocators.orangeHRM_Locators.*;
import static utils.orangeHRMConstants.LOGIN_PAGE_TITLE;

public class POM_SearchBarPage {

    WebDriver driver;
    WebDriverWait wait;

    public POM_SearchBarPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // -------- Login Actions --------
    public void loginToOrangeHRM(String usernameText, String passwordText) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(username)).sendKeys(usernameText);
        driver.findElement(password).sendKeys(passwordText);
        driver.findElement(loginButton).click();
    }

    public boolean verifyLoginPageTitle() {
        boolean status = driver.getTitle().equals(LOGIN_PAGE_TITLE);
        if (status) {
            System.out.println("Login page title displayed successfully.");
        }
        return status;
    }

    // -------- Search bar --------
    public boolean searchAdmin(String adminName) {
        try {
            WebElement search = wait.until(ExpectedConditions.visibilityOfElementLocated(searchBar));
            search.clear();
            search.sendKeys(adminName);

            // Wait for search result to appear
            WebElement result = wait.until(ExpectedConditions.visibilityOfElementLocated(searchAdmin));
            return result.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean searchPIM(String pimName) {
        try {
            WebElement search = wait.until(ExpectedConditions.visibilityOfElementLocated(searchBar));
            search.clear();
            search.sendKeys(pimName);

            // Wait for search result to appear
            WebElement result = wait.until(ExpectedConditions.visibilityOfElementLocated(searchPIM));
            return result.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
