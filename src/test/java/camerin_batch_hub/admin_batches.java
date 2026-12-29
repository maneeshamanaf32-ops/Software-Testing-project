package camerin_batch_hub;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.ExpectedConditions;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

public class admin_batches {

    admin common = new admin();
    WebDriver driver;

    // Batch locators
    By batchCode = By.xpath("//input[@placeholder='Batch code (CAM26-99)']");
    By batchCourse = By.xpath("(//main//div[@class='bar']/select)[1]");
    By batchFaculty = By.xpath("(//main//div[@class='bar']/select)[2]");
    By batchSlot = By.xpath("(//main//div[@class='bar']/select)[3]");
    By batchDate = By.xpath("//main//input[@type='date']");
    By createBatch = By.xpath("//main//button[normalize-space()='Create']");

    By batchRows = By.xpath("//main//table/tbody/tr");

    // Find a specific batch anywhere in the table
    By createdBatchRow = By.xpath(
        "//main//table/tbody/tr[.//td[contains(normalize-space(.),'CAM26-99')]]"
    );

    @BeforeClass
    public void setup() {

        common.startApplication();
        driver = common.getDriver();

        common.clickElement(common.batchesTab);

        common.wait.until(
            ExpectedConditions.visibilityOfElementLocated(batchCode)
        );

        common.wait.until(
            ExpectedConditions.presenceOfAllElementsLocatedBy(batchRows)
        );

        System.out.println("Batch testing started");
    }

    // TC_001 - Create batch with valid details
    @Test(priority = 1)
    public void TC_001_CreateBatchWithValidDetails() {

        // Enter valid batch details
        common.enterText(batchCode, "CAM26-99");

        common.selectDropdown(batchCourse, "AI (0 mo)");
        common.selectDropdown(batchFaculty, "Meera Faculty");
        common.selectDropdown(batchSlot, "Slot 1");

        common.enterText(batchDate, "2026-12-25");

        // Click Create
        common.clickElement(createBatch);

        // Wait for the specific batch to appear
        common.wait.until(
            ExpectedConditions.visibilityOfElementLocated(createdBatchRow)
        );

        Assert.assertTrue(
            driver.findElement(createdBatchRow).isDisplayed(),
            "Batch CAM26-99 was not created"
        );

        System.out.println(
            "TC_001 PASS - Batch created successfully with valid details"
        );
    }

    // TC_002 - Create batch with invalid details
    @Test(priority = 2)
    public void TC_002_CreateBatchWithInvalidDetails() {

        int beforeCount = driver.findElements(batchRows).size();

        // Enter invalid batch details
        common.enterText(batchCode, "@@@###");

        // Leave course and faculty unselected
        new Select(driver.findElement(batchCourse)).selectByIndex(0);
        new Select(driver.findElement(batchFaculty)).selectByIndex(0);

        common.selectDropdown(batchSlot, "Slot 5");

        // Enter invalid past date
        common.enterText(batchDate, "1983-10-31");

        // Click Create
        common.clickElement(createBatch);

        // Wait for application response
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            Assert.fail("Test interrupted");
        }

        int afterCount = driver.findElements(batchRows).size();

        Assert.assertEquals(
            afterCount,
            beforeCount,
            "FAIL - Application created a batch with invalid details"
        );

        System.out.println(
            "TC_002 PASS - Invalid batch details were rejected"
        );
    }

    @AfterClass
    public void closeBrowser() {
        common.closeBrowser();
    }
}