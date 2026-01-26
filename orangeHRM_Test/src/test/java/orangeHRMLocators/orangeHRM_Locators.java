package orangeHRMLocators;

import org.openqa.selenium.By;

public class orangeHRM_Locators {
    public static final By username = By.xpath("//input[@name='username'][@placeholder='Username']");
    public static final By password = By.xpath("//input[@name='password'][@placeholder='Password']");
    public static final By loginButton = By.xpath("//button[@type='submit']");
    public static final By invalidError = By.xpath("//*[@class=\"oxd-text oxd-text--p oxd-alert-content-text\"]");
    public static final By searchBar = By.xpath("//input[@class='oxd-input oxd-input--active'][@placeholder='Search']");
    public static final By dashboardHeader = By.xpath("//span[@class='oxd-topbar-header-breadcrumb'");
    public static final By searchAdmin = By.xpath("//span[text()='Admin']");
    public static final By searchPIM = By.xpath("//span[contains(@class,'oxd-main-menu-item--name') and text()='PIM']");
}
