
package camerin_batch_hub;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

public class syllabus {

    WebDriver driver;
    WebDriverWait wait;

    // Login and browser setup
    @BeforeClass
    public void setup() {

        EdgeOptions options = new EdgeOptions();
        options.addArguments("--start-maximized");

        driver = new EdgeDriver(options);

        wait = new WebDriverWait(
            driver,
            Duration.ofSeconds(20)
        );

        // Open website
        driver.get("https://batch-hub-kappa.vercel.app/");

        // Enter Username
        wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//*[@id='root']/form/input[1]")
        )).sendKeys("lead");

        // Enter Password - same method as Student class
        String password = System.getenv("BATCH_HUB_PASSWORD");

        Assert.assertNotNull(
            password,
            "Password environment variable missing"
        );

        wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//*[@id='root']/form/input[2]")
        )).sendKeys(password);

        // Click Login
        wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//button[normalize-space()='Sign in']")
        )).click();

        // Verify Dashboard
        wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//*[normalize-space()='Overview']")
        ));

        System.out.println("Login successful");

    }

    // Open Batch and Syllabus Page
    public void openSyllabusPage() {

        // Open DEMO-01 batch
        By openBatch = By.xpath(
            "//*[self::button or self::a][normalize-space()='Open']"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
            openBatch
        )).click();

        // Verify batch opened
        wait.until(ExpectedConditions.textToBePresentInElementLocated(
            By.tagName("body"), "DEMO-01"
        ));

        System.out.println("Batch opened successfully");

        // Click Syllabus navigation
        By syllabusButton = By.xpath(
            "//*[@id='root']/div/nav/button[4]"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
            syllabusButton
        )).click();

        // Verify Syllabus page
        wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//*[normalize-space()='Syllabus']")
        ));

    }

    // TC_036 - Verify Syllabus Page
    @Test(priority = 1)
    public void TC_036_VerifySyllabusPage() {

        openSyllabusPage();

        WebElement heading = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[normalize-space()='Syllabus']")
            )
        );

        Assert.assertTrue(
            heading.isDisplayed(),
            "Syllabus page is not displayed"
        );

        System.out.println(
            "TC_036 PASS - Syllabus page displayed"
        );
    }

    // TC_037 - Verify Syllabus Navigation
    @Test(priority = 2)
    public void TC_037_VerifySyllabusNavigation() {

        // Verify current page heading
        WebElement heading = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[normalize-space()='Syllabus']")
            )
        );

        Assert.assertTrue(
            heading.isDisplayed(),
            "Syllabus navigation failed"
        );

        System.out.println(
            "TC_037 PASS - Syllabus navigation successful"
        );
    }

    // TC_038 - Verify Syllabus Page Heading
    @Test(priority = 3)
    public void TC_038_VerifySyllabusPageHeading() {

        By syllabusHeading = By.xpath(
            "//*[normalize-space()='Syllabus']"
        );

        WebElement heading = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                syllabusHeading
            )
        );

        Assert.assertTrue(
            heading.isDisplayed(),
            "Syllabus heading is not displayed"
        );

        System.out.println(
            "TC_038 PASS - Syllabus heading verified"
        );
    }

    // TC_039 - Verify Syllabus List
    @Test(priority = 4)
    public void TC_039_VerifySyllabusList() {

        By syllabusList = By.xpath("//table/tbody/tr");

        List<WebElement> rows = wait.until(
            ExpectedConditions.visibilityOfAllElementsLocatedBy(
                syllabusList
            )
        );

        Assert.assertTrue(
            rows.size() > 0,
            "No syllabus records found"
        );

        System.out.println(
            "TC_039 PASS - Syllabus records found: "
            + rows.size()
        );
    }

    // TC_040 - Verify Syllabus Action Button
    @Test(priority = 5)
    public void TC_040_VerifySyllabusActionButton() {

        By actionButton = By.xpath(
            "//*[@id='root']/div/main/div/table/tbody/tr[2]/td[4]/button"
        );

        WebElement button = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                actionButton
            )
        );

        Assert.assertTrue(
            button.isDisplayed(),
            "Syllabus action button is not displayed"
        );

        Assert.assertTrue(
            button.isEnabled(),
            "Syllabus action button is not enabled"
        );

        System.out.println(
            "TC_040 PASS - Syllabus action button verified"
        );
    }

    // Close Browser
    @AfterClass(alwaysRun = true)
    public void closeBrowser() {

        if (driver != null) {

            driver.quit();
            driver = null;

            System.out.println(
                "Browser closed successfully"
            );
        }
    }
}
