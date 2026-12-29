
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

public class student {

    WebDriver driver;
    WebDriverWait wait;

    // Login and browser setup
    @BeforeClass
    public void setup() {

        EdgeOptions options = new EdgeOptions();
        options.addArguments("--start-maximized");

        driver = new EdgeDriver(options);

        wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        driver.get("https://batch-hub-kappa.vercel.app/");

        // Enter Username
        wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//*[@id='root']/form/input[1]")
        )).sendKeys("lead");

        // Enter Password
        String password = System.getenv("BATCH_HUB_PASSWORD");

        Assert.assertNotNull(password,
                "Password environment variable missing");

        wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//*[@id='root']/form/input[2]")
        )).sendKeys(password);

        // Click Login
        wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//button[normalize-space()='Sign in']")
        )).click();

        // Verify Dashboard is displayed
        wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//*[normalize-space()='Overview']")
        ));

        System.out.println("Login successful");

    }

    // Open DEMO-01 and Students page
    public void openStudentsPage() {

        By openBatch = By.xpath(
            "//*[self::button or self::a][normalize-space()='Open']"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
            openBatch
        )).click();

        wait.until(ExpectedConditions.textToBePresentInElementLocated(
            By.tagName("body"), "DEMO-01"
        ));

        By studentsButton = By.xpath(
            "//*[normalize-space()='Students']"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
            studentsButton
        )).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//*[normalize-space()='Students']")
        ));

    }

    // TC_025 - Verify Students Page
    @Test(priority = 1)
    public void TC_025_VerifyStudentsPage() {

        openStudentsPage();

        WebElement heading = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[normalize-space()='Students']")
            )
        );

        Assert.assertTrue(heading.isDisplayed());

        System.out.println(
            "TC_025 PASS - Students page displayed"
        );
    }

    // TC_026 - Verify Student List
    @Test(priority = 2)
    public void TC_026_VerifyStudentList() {

        List<WebElement> rows = wait.until(
            ExpectedConditions.visibilityOfAllElementsLocatedBy(
                By.xpath("//tbody/tr")
            )
        );

        Assert.assertTrue(
            rows.size() > 0,
            "Student list is empty"
        );

        System.out.println(
            "TC_026 PASS - Student records found: " + rows.size()
        );
    }

    // TC_027 - Click Add Student
    @Test(priority = 3)
    public void TC_027_AddNewStudent() {

        By addStudent = By.xpath(
            "//*[@id='root']/div/main/div[1]/form/button"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
            addStudent
        )).click();

        System.out.println(
            "TC_027 PASS - Add Student button clicked"
        );
    }

    // TC_028 - Verify Add Student Form
    @Test(priority = 4)
    public void TC_028_VerifyAddStudentForm() {

        WebElement form = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[@id='root']/div/main/div[1]/form")
            )
        );

        Assert.assertTrue(
            form.isDisplayed(),
            "Add Student form is not displayed"
        );

        System.out.println(
            "TC_028 PASS - Add Student form displayed"
        );
    }

    // TC_029 - Verify Student Name Field
    @Test(priority = 5)
    public void TC_029_VerifyStudentNameField() {

        By studentName = By.xpath(
            "//*[@id='root']/div/main/div[1]/form/input[1]"
        );

        WebElement nameField = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                studentName
            )
        );

        Assert.assertTrue(nameField.isDisplayed());
        Assert.assertTrue(nameField.isEnabled());

        System.out.println(
            "TC_029 PASS - Student Name field verified"
        );
    }

    // TC_030 - Enter Student Name
    @Test(priority = 6)
    public void TC_030_EnterStudentName() {

        By studentName = By.xpath(
            "//*[@id='root']/div/main/div[1]/form/input[1]"
        );

        WebElement nameField = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                studentName
            )
        );

        nameField.clear();
        nameField.sendKeys("Sree");

        Assert.assertEquals(
            nameField.getAttribute("value"),
            "Sree"
        );

        System.out.println(
            "TC_030 PASS - Student name entered successfully"
        );
    }

    // TC_031 - Verify Student Name Input
    @Test(priority = 7)
    public void TC_031_VerifyStudentNameInput() {

        By studentName = By.xpath(
            "//*[@id='root']/div/main/div[1]/form/input[1]"
        );

        WebElement nameField = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                studentName
            )
        );

        Assert.assertEquals(
            nameField.getAttribute("value"),
            "Sree"
        );

        System.out.println(
            "TC_031 PASS - Student name verified"
        );
    }

    // TC_032 - Clear Student Name Field
    @Test(priority = 8)
    public void TC_032_ClearStudentNameField() {

        By studentName = By.xpath(
            "//*[@id='root']/div/main/div[1]/form/input[1]"
        );

        WebElement nameField = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                studentName
            )
        );

        nameField.clear();

        Assert.assertEquals(
            nameField.getAttribute("value"),
            ""
        );

        System.out.println(
            "TC_032 PASS - Student name field cleared"
        );
    }

    // TC_033 - Verify Empty Student Name
    @Test(priority = 9)
    public void TC_033_EmptyStudentNameSubmission() {

        By studentName = By.xpath(
            "//*[@id='root']/div/main/div[1]/form/input[1]"
        );

        WebElement nameField = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                studentName
            )
        );

        nameField.clear();

        Assert.assertEquals(
            nameField.getAttribute("value"),
            ""
        );

        System.out.println(
            "TC_033 PASS - Empty student name precondition verified"
        );
    }

    // TC_034 - Verify Special Characters in Student Name
    @Test(priority = 10)
    public void TC_034_VerifySpecialCharactersInStudentName() {

        By studentName = By.xpath(
            "//*[@id='root']/div/main/div[1]/form/input[1]"
        );

        WebElement nameField = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                studentName
            )
        );

        String testName = "Sree@123";

        nameField.clear();
        nameField.sendKeys(testName);

        Assert.assertEquals(
            nameField.getAttribute("value"),
            testName
        );

        System.out.println(
            "TC_034 PASS - Special characters entered"
        );
    }

    // TC_035 - Verify Numeric Input in Student Name
    @Test(priority = 11)
    public void TC_035_VerifyNumericInputInStudentName() {

        By studentName = By.xpath(
            "//*[@id='root']/div/main/div[1]/form/input[1]"
        );

        WebElement nameField = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                studentName
            )
        );

        String testName = "123456";

        nameField.clear();
        nameField.sendKeys(testName);

        Assert.assertEquals(
            nameField.getAttribute("value"),
            testName
        );

        System.out.println(
            "TC_035 PASS - Numeric input entered"
        );
    }

    // Close Browser
    @AfterClass(alwaysRun = true)
    public void tearDown() {

        if (driver != null) {

            driver.quit();
            driver = null;

            System.out.println(
                "Browser closed successfully"
            );
        }
    }
}
