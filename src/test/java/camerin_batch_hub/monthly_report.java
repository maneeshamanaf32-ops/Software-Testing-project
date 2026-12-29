
package camerin_batch_hub;

import java.time.Duration;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Map;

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

public class monthly_report {

    WebDriver driver;
    WebDriverWait wait;
    Path downloadFolder;

    // Browser setup and login
    @BeforeClass
    public void setup() throws Exception {

        // Create download folder
        downloadFolder = Paths.get(
            System.getProperty("user.dir"),
            "target",
            "monthly-report-downloads"
        );

        Files.createDirectories(downloadFolder);

        // Edge browser setup
        EdgeOptions options = new EdgeOptions();
        options.addArguments("--start-maximized");

        options.setExperimentalOption(
            "prefs",
            Map.of(
                "download.default_directory",
                downloadFolder.toAbsolutePath().toString(),
                "download.prompt_for_download",
                false,
                "download.directory_upgrade",
                true
            )
        );

        driver = new EdgeDriver(options);

        wait = new WebDriverWait(
            driver,
            Duration.ofSeconds(20)
        );

        // Open website
        driver.get("https://batch-hub-kappa.vercel.app/");

        // Enter username
        wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[@id='root']/form/input[1]")
            )
        ).sendKeys("lead");

        // Enter password
        String password = System.getenv("BATCH_HUB_PASSWORD");

        Assert.assertNotNull(
            password,
            "Password environment variable missing"
        );

        wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[@id='root']/form/input[2]")
            )
        ).sendKeys(password);

        // Click login
        wait.until(
            ExpectedConditions.elementToBeClickable(
                By.xpath("//button[normalize-space()='Sign in']")
            )
        ).click();

        // Verify Overview
        wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[normalize-space()='Overview']")
            )
        );

        System.out.println("Login successful");

        // Open batch
        By openBatch = By.xpath(
            "//*[self::button or self::a][normalize-space()='Open']"
        );

        wait.until(
            ExpectedConditions.elementToBeClickable(openBatch)
        ).click();

        // Verify batch opened
        wait.until(
            ExpectedConditions.textToBePresentInElementLocated(
                By.tagName("body"),
                "DEMO-01"
            )
        );

        System.out.println("Batch opened successfully");
    }

    // TC_051 - Verify Monthly Report Navigation
    @Test(priority = 1)
    public void TC_051_VerifyMonthlyReportNavigation() {

        By monthlyReport = By.xpath(
            "//nav//button[contains(normalize-space(),'Monthly')]"
        );

        wait.until(
            ExpectedConditions.elementToBeClickable(monthlyReport)
        ).click();

        // Verify Monthly Report page
        By masterReport = By.xpath(
            "//main//*[contains(normalize-space(),'Master report')]"
        );

        WebElement report = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                masterReport
            )
        );

        Assert.assertTrue(
            report.isDisplayed(),
            "Monthly Report page did not open"
        );

        System.out.println(
            "TC_051 PASS - Monthly Report page opened successfully"
        );
    }

    // TC_052 - Verify Export CSV Functionality
    @Test(priority = 2)
    public void TC_052_VerifyExportCSV() {

        // Verify Monthly Report page
        By masterReport = By.xpath(
            "//main//*[contains(normalize-space(),'Master report')]"
        );

        wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                masterReport
            )
        );

        // Count existing CSV files before download
        File folder = downloadFolder.toFile();

        File[] beforeFiles = folder.listFiles(
            (dir, name) ->
                name.toLowerCase().endsWith(".csv")
        );

        int beforeCount = beforeFiles == null
            ? 0
            : beforeFiles.length;

        // Locate Export CSV button
        By exportCSV = By.xpath(
            "//main//button[normalize-space()='Export CSV']"
        );

        WebElement exportButton = wait.until(
            ExpectedConditions.elementToBeClickable(
                exportCSV
            )
        );

        Assert.assertTrue(
            exportButton.isDisplayed(),
            "Export CSV button is not displayed"
        );

        Assert.assertTrue(
            exportButton.isEnabled(),
            "Export CSV button is not enabled"
        );

        // Click Export CSV
        exportButton.click();

        System.out.println(
            "Export CSV button clicked successfully"
        );

        // Verify CSV file download
        boolean downloaded = false;

        long endTime = System.currentTimeMillis() + 15000;

        while (System.currentTimeMillis() < endTime) {

            File[] csvFiles = folder.listFiles(
                (dir, name) ->
                    name.toLowerCase().endsWith(".csv")
            );

            File[] temporaryFiles = folder.listFiles(
                (dir, name) ->
                    name.toLowerCase().endsWith(".crdownload")
            );

            int currentCount = csvFiles == null
                ? 0
                : csvFiles.length;

            boolean downloadInProgress =
                temporaryFiles != null
                && temporaryFiles.length > 0;

            if (currentCount > beforeCount
                    && !downloadInProgress) {

                downloaded = true;
                break;
            }

            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();

                Assert.fail(
                    "CSV download wait was interrupted"
                );
            }
        }

        Assert.assertTrue(
            downloaded,
            "CSV file was not downloaded successfully"
        );

        System.out.println(
            "TC_052 PASS - CSV file downloaded successfully"
        );
    }

    // Close browser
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
