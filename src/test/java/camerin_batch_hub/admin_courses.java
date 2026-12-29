
package camerin_batch_hub;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

public class admin_courses {

    admin common = new admin();
    WebDriver driver;

    // Course locators
    By courseName = By.xpath("//input[@placeholder='New course name']");
    By duration = By.xpath("//input[@type='number']");
    By addCourse = By.xpath("//main//button[normalize-space()='Add course']");
    By courseRows = By.xpath("//main//table/tbody/tr");

    @BeforeClass
    public void setup() {

        common.startApplication();
        driver = common.getDriver();

        common.clickElement(common.coursesTab);

        common.wait.until(
            ExpectedConditions.visibilityOfElementLocated(courseName)
        );

        System.out.println("Courses testing started");
    }

    // TC_001 - Add new course
    @Test
    public void TC_001_AddNewCourse() {

        String newCourse = "AI Testing";

        // Enter course details
        common.enterText(courseName, newCourse);
        common.enterText(duration, "3");

        // Click Add Course
        common.clickElement(addCourse);

        // Verify the new course in the table
        By createdCourse = By.xpath(
            "//main//table/tbody/tr[.//td[contains(normalize-space(.),'"
            + newCourse + "')]]"
        );

        common.wait.until(
            ExpectedConditions.visibilityOfElementLocated(createdCourse)
        );

        Assert.assertTrue(
            driver.findElement(createdCourse).isDisplayed(),
            "New course was not added successfully"
        );

        System.out.println(
            "TC_001 PASS - New course added successfully"
        );
    }

    @AfterClass
    public void closeBrowser() {
        common.closeBrowser();
    }
}
