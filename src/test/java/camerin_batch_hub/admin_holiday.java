
package camerin_batch_hub;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

public class admin_holiday {

    admin common = new admin();
    WebDriver driver;

    // Holiday locators
    By holidayDate = By.xpath("//input[@type='date']");
    By holidayName = By.xpath("//input[@placeholder='Holiday name']");
    By addHoliday = By.xpath("//main//button[normalize-space()='Add holiday']");

    String holiday = "Xmas Holiday";

    @BeforeClass
    public void setup() {

        common.startApplication();
        driver = common.getDriver();

        common.clickElement(common.holidaysTab);

        common.wait.until(
            ExpectedConditions.visibilityOfElementLocated(holidayDate)
        );

        System.out.println("Holidays testing started");
    }

    // Enter date using the native HTML input setter
    public void enterHolidayDate(String date) {

        JavascriptExecutor js = (JavascriptExecutor) driver;

        String actualDate = (String) js.executeScript(
            "const el = arguments[0];" +
            "const setter = Object.getOwnPropertyDescriptor(" +
            "window.HTMLInputElement.prototype, 'value').set;" +
            "setter.call(el, arguments[1]);" +
            "el.dispatchEvent(new Event('input', {bubbles:true}));" +
            "el.dispatchEvent(new Event('change', {bubbles:true}));" +
            "return el.value;",
            driver.findElement(holidayDate), date
        );

        System.out.println("Entered date: " + actualDate);

        Assert.assertEquals(
            actualDate,
            date,
            "Holiday date was not entered correctly"
        );
    }

    // TC_001 - Add holiday with valid details
    @Test(priority = 1)
    public void TC_001_AddHolidayWithValidDetails() {

        enterHolidayDate("2026-12-25");

        common.enterText(holidayName, holiday);

        common.clickElement(addHoliday);

        By createdHoliday = By.xpath(
            "//main//table/tbody/tr[contains(.,'Xmas Holiday')]"
        );

        common.wait.until(
            ExpectedConditions.visibilityOfElementLocated(createdHoliday)
        );

        Assert.assertTrue(
            driver.findElement(createdHoliday).isDisplayed(),
            "Valid holiday was not added"
        );

        System.out.println(
            "TC_001 PASS - Holiday added successfully"
        );
    }

    // TC_002 - Remove holiday
    @Test(priority = 2)
    public void TC_002_RemoveHoliday() {

        By existingHoliday = By.xpath(
            "//main//table/tbody/tr[contains(.,'Xmas Holiday')]"
        );

        common.wait.until(
            ExpectedConditions.presenceOfElementLocated(existingHoliday)
        );

        By removeButton = By.xpath(
            "//main//table/tbody/tr[contains(.,'Xmas Holiday')]" +
            "//button[normalize-space()='Remove']"
        );

        common.clickElement(removeButton);

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            Assert.fail("Test interrupted");
        }

        boolean holidayStillExists =
            !driver.findElements(existingHoliday).isEmpty();

        Assert.assertFalse(
            holidayStillExists,
            "FAIL - Remove button did not remove the holiday"
        );

        System.out.println(
            "TC_002 PASS - Holiday removed successfully"
        );
    }

    @AfterClass
    public void closeBrowser() {
        common.closeBrowser();
    }
}
