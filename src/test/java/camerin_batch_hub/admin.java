
package camerin_batch_hub;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.testng.Assert;

public class admin {

    public WebDriver driver;
    public WebDriverWait wait;

    // LOGIN LOCATORS
    private By username = By.xpath("//*[@id='root']/form/input[1]");
    private By passwordField = By.xpath("//*[@id='root']/form/input[2]");
    private By loginButton = By.xpath("//button[normalize-space()='Sign in']");

    // ADMIN NAVIGATION LOCATOR
    private By adminTab = By.xpath("//nav//button[normalize-space()='Admin']");

    // ADMIN MODULE LOCATORS
    public By slotsTab = By.xpath("//button[normalize-space()='Slots']");
    public By batchesTab = By.xpath("//button[normalize-space()='Batches']");
    public By facultyTab = By.xpath("//button[normalize-space()='Faculty']");
    public By coursesTab = By.xpath("//button[normalize-space()='Courses']");
    public By holidaysTab = By.xpath("//button[normalize-space()='Holidays']");

    // COMMON BROWSER SETUP AND LOGIN
    public void startApplication() {

        EdgeOptions options = new EdgeOptions();
        options.addArguments("--start-maximized");

        driver = new EdgeDriver(options);

        wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        driver.get("https://batch-hub-kappa.vercel.app/");

        String password = System.getenv("BATCH_HUB_PASSWORD");

        Assert.assertNotNull(password,
                "BATCH_HUB_PASSWORD environment variable is missing");

        wait.until(ExpectedConditions.visibilityOfElementLocated(username))
                .sendKeys("lead");

        driver.findElement(passwordField).sendKeys(password);

        clickElement(loginButton);

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[normalize-space()='Overview']")));

        System.out.println("Login successful");

        clickElement(adminTab);

        wait.until(ExpectedConditions.visibilityOfElementLocated(slotsTab));

        System.out.println("Admin page opened successfully");
    }

    // COMMON METHOD: CLICK ELEMENT
    public void clickElement(By locator) {

        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    // COMMON METHOD: ENTER TEXT
    public void enterText(By locator, String value) {

        WebElement element = wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator));

        element.clear();

        if (value != null && !value.isEmpty()) {
            element.sendKeys(value);
        }
    }

    // COMMON METHOD: VERIFY ELEMENT
    public boolean verifyElement(By locator) {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator))
                .isDisplayed();
    }

    // COMMON METHOD: GET TEXT
    public String getText(By locator) {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator))
                .getText();
    }

    // COMMON METHOD: SELECT DROPDOWN
    public void selectDropdown(By locator, String value) {

        WebElement element = wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator));

        Select dropdown = new Select(element);

        dropdown.selectByVisibleText(value);
    }

    // COMMON METHOD: GET ROW COUNT
    public int getRowCount(By locator) {

        return driver.findElements(locator).size();
    }

    // COMMON METHOD: OPEN ADMIN MODULE
    public void openModule(By locator) {

        // Check whether the requested module is available
        if (driver.findElements(locator).isEmpty()) {

            // Return to Admin navigation
            clickElement(adminTab);

        }

        clickElement(locator);

        System.out.println("Admin module opened successfully");
    }

    // COMMON METHOD: GET DRIVER
    public WebDriver getDriver() {

        return driver;
    }

    // COMMON METHOD: CLOSE BROWSER
    public void closeBrowser() {

        if (driver != null) {

            driver.quit();

            driver = null;
            wait = null;

            System.out.println("Browser closed successfully");
        }
    }
}
