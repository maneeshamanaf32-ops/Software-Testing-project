
package camerin_batch_hub;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

public class admin_faculty {

    admin common = new admin();
    WebDriver driver;

    // Faculty locators
    By fullName = By.xpath("//input[@placeholder='Full name']");
    By facultyUsername = By.xpath("//input[@placeholder='Username']");
    By facultyPassword = By.xpath("//input[@placeholder='Password (min 8)']");
    By facultyRole = By.xpath("//main//select");
    By createFaculty = By.xpath("//main//button[normalize-space()='Create']");
    By facultyRows = By.xpath("//main//table/tbody/tr");

    @BeforeClass
    public void setup() {

        common.startApplication();
        driver = common.getDriver();

        common.clickElement(common.facultyTab);

        common.wait.until(
            ExpectedConditions.visibilityOfElementLocated(fullName)
        );

        System.out.println("Faculty testing started");
    }

    // TC_001 - Add faculty with valid details
    @Test(priority = 1)
    public void TC_001_AddFacultyWithValidDetails() {

        String name = "Aneesha Test";
        String username = "aneesha_test";

        // Enter valid faculty details
        common.enterText(fullName, name);
        common.enterText(facultyUsername, username);
        common.enterText(facultyPassword, "Test123456");

        common.clickElement(createFaculty);

        // Verify the newly added faculty in the table
        By createdFaculty = By.xpath(
            "//main//table/tbody/tr[.//td[normalize-space()='"
            + username + "']]"
        );

        common.wait.until(
            ExpectedConditions.visibilityOfElementLocated(createdFaculty)
        );

        Assert.assertTrue(
            driver.findElement(createdFaculty).isDisplayed(),
            "Valid faculty was not added"
        );

        System.out.println(
            "TC_001 PASS - Faculty added successfully"
        );
    }

    // TC_002 - Add faculty with invalid details
    @Test(priority = 2)
    public void TC_002_AddFacultyWithInvalidDetails() {

        String invalidUsername = "3333333";

        // Enter invalid faculty details
        common.enterText(fullName, "rigrijguh");
        common.enterText(facultyUsername, invalidUsername);
        common.enterText(facultyPassword, "12345678");

        // Click Create
        common.clickElement(createFaculty);

        // Wait for the application response
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            Assert.fail("Test interrupted");
        }

        // Check whether invalid faculty was added
        By invalidFaculty = By.xpath(
            "//main//table/tbody/tr[.//td[normalize-space()='"
            + invalidUsername + "']]"
        );

        boolean facultyAdded =
            !driver.findElements(invalidFaculty).isEmpty();

        Assert.assertFalse(
            facultyAdded,
            "FAIL - Application accepted invalid faculty details"
        );

        System.out.println(
            "TC_002 PASS - Invalid faculty details rejected"
        );
    }

    @AfterClass
    public void closeBrowser() {
        common.closeBrowser();
    }
}
