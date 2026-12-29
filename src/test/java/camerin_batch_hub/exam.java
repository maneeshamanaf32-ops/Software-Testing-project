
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
import org.openqa.selenium.support.ui.Select;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

public class exam {

    WebDriver driver;
    WebDriverWait wait;

    // Browser setup and login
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

        // Wait for Overview
        wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[normalize-space()='Overview']")
            )
        );

        System.out.println("Login successful");

        // Open first batch
        By openBatch = By.xpath(
            "//*[self::button or self::a][normalize-space()='Open']"
        );

        wait.until(
            ExpectedConditions.elementToBeClickable(openBatch)
        ).click();

        // Verify batch opened
        wait.until(
            ExpectedConditions.textToBePresentInElementLocated(
                By.tagName("body"), "DEMO-01"
            )
        );

        System.out.println("Batch opened successfully");
    }

    // TC_041 - Verify Exam Page
    @Test(priority = 1)
    public void TC_041_VerifyExamPage() {

        By examsButton = By.xpath(
            "//*[@id='root']/div/nav/button[5]"
        );

        wait.until(
            ExpectedConditions.elementToBeClickable(examsButton)
        ).click();

        By examHeading = By.xpath(
            "//main//h2[normalize-space()='New exam']"
        );

        WebElement heading = wait.until(
            ExpectedConditions.visibilityOfElementLocated(examHeading)
        );

        Assert.assertTrue(
            heading.isDisplayed(),
            "Exam page is not displayed"
        );

        System.out.println(
            "TC_041 PASS - Exam page verified successfully"
        );
    }

    // TC_042 - Verify Exam Page Content
    @Test(priority = 2)
    public void TC_042_VerifyExamPageContent() {

        By examPage = By.xpath("//*[@id='root']/div/main");

        WebElement page = wait.until(
            ExpectedConditions.visibilityOfElementLocated(examPage)
        );

        Assert.assertTrue(
            page.isDisplayed(),
            "Exam page content is not displayed"
        );

        Assert.assertTrue(
            page.getText().trim().length() > 0,
            "Exam page content is empty"
        );

        System.out.println(
            "TC_042 PASS - Exam page content verified successfully"
        );
    }

    // TC_043 - Verify Exam Type Dropdown
    @Test(priority = 3)
    public void TC_043_VerifyExamTypeDropdown() {

        By dropdownLocator = By.xpath("//main//select");

        List<WebElement> dropdowns = wait.until(
            ExpectedConditions.presenceOfAllElementsLocatedBy(
                dropdownLocator
            )
        );

        Assert.assertTrue(
            dropdowns.size() > 0,
            "Exam Type dropdown not found"
        );

        WebElement examType = dropdowns.get(0);

        Assert.assertTrue(examType.isDisplayed());
        Assert.assertTrue(examType.isEnabled());

        Select select = new Select(examType);

        Assert.assertTrue(
            select.getOptions().size() >= 2,
            "Exam Type options are missing"
        );

        System.out.println(
            "TC_043 PASS - Exam Type dropdown verified successfully"
        );
    }

    // TC_044 - Verify Weekly Exam Selection
    @Test(priority = 4)
    public void TC_044_VerifyWeeklyExamSelection() {

        By examType = By.xpath("//main//select");

        WebElement dropdown = wait.until(
            ExpectedConditions.visibilityOfElementLocated(examType)
        );

        Select select = new Select(dropdown);

        select.selectByVisibleText("Weekly exam");

        String selectedValue = select
            .getFirstSelectedOption()
            .getText();

        Assert.assertEquals(
            selectedValue.trim(),
            "Weekly exam",
            "Weekly exam was not selected"
        );

        System.out.println(
            "TC_044 PASS - Weekly exam selected successfully"
        );
    }

    // TC_045 - Verify Mock Interview Selection
    @Test(priority = 5)
    public void TC_045_VerifyMockInterviewSelection() {

        By examType = By.xpath("//main//select");

        WebElement dropdown = wait.until(
            ExpectedConditions.visibilityOfElementLocated(examType)
        );

        Select select = new Select(dropdown);

        select.selectByVisibleText("Mock interview");

        String selectedValue = select
            .getFirstSelectedOption()
            .getText();

        Assert.assertEquals(
            selectedValue.trim(),
            "Mock interview",
            "Mock interview was not selected"
        );

        System.out.println(
            "TC_045 PASS - Mock interview selected successfully"
        );
    }

    // TC_046 - Verify Exam Name Field
    @Test(priority = 6)
    public void TC_046_VerifyExamNameField() {

        By examName = By.xpath(
            "//main//input[@placeholder='Exam name']"
        );

        WebElement nameField = wait.until(
            ExpectedConditions.visibilityOfElementLocated(examName)
        );

        Assert.assertTrue(nameField.isDisplayed());
        Assert.assertTrue(nameField.isEnabled());

        System.out.println(
            "TC_046 PASS - Exam Name field verified successfully"
        );
    }

    // TC_047 - Enter Exam Name
    @Test(priority = 7)
    public void TC_047_EnterExamName() {

        By examName = By.xpath(
            "//main//input[@placeholder='Exam name']"
        );

        WebElement nameField = wait.until(
            ExpectedConditions.visibilityOfElementLocated(examName)
        );

        nameField.clear();
        nameField.sendKeys("Weekly Test 047");

        Assert.assertEquals(
            nameField.getAttribute("value"),
            "Weekly Test 047",
            "Exam name was not entered correctly"
        );

        System.out.println(
            "TC_047 PASS - Exam name entered successfully"
        );
    }

    // TC_048 - Verify Monthly Report Page Navigation
    @Test(priority = 8)
    public void TC_048_VerifyMonthlyReportPageNavigation() {

        By monthlyReport = By.xpath(
            "//nav//button[contains(normalize-space(),'Monthly')]"
        );

        wait.until(
            ExpectedConditions.elementToBeClickable(monthlyReport)
        ).click();

        By masterReport = By.xpath(
            "//main//*[contains(normalize-space(),'Master report')]"
        );

        WebElement report = wait.until(
            ExpectedConditions.visibilityOfElementLocated(masterReport)
        );

        Assert.assertTrue(
            report.isDisplayed(),
            "Monthly Report page did not open"
        );

        System.out.println(
            "TC_048 PASS - Monthly Report navigation verified successfully"
        );
    }

    // TC_049 - Verify Admin Page Navigation
    @Test(priority = 9)
    public void TC_049_VerifyAdminPageNavigation() {

        By adminButton = By.xpath(
            "//nav//button[normalize-space()='Admin']"
        );

        wait.until(
            ExpectedConditions.elementToBeClickable(adminButton)
        ).click();

        By mainContent = By.xpath(
            "//*[@id='root']/div/main"
        );

        WebElement adminPage = wait.until(
            ExpectedConditions.visibilityOfElementLocated(mainContent)
        );

        Assert.assertTrue(adminPage.isDisplayed());

        Assert.assertFalse(
            adminPage.getText().trim().isEmpty(),
            "Admin page content is empty"
        );

        System.out.println(
            "TC_049 PASS - Admin page navigation verified successfully"
        );
    }

    // TC_050 - Verify Sign Out Functionality
    @Test(priority = 10)
    public void TC_050_VerifySignOutFunctionality() {

        By signOut = By.xpath(
            "//header//button[normalize-space()='Sign out']"
        );

        WebElement signOutButton = wait.until(
            ExpectedConditions.elementToBeClickable(signOut)
        );

        signOutButton.click();

        By loginField = By.xpath(
            "//*[@id='root']/form/input[1]"
        );

        WebElement loginPage = wait.until(
            ExpectedConditions.visibilityOfElementLocated(loginField)
        );

        Assert.assertTrue(
            loginPage.isDisplayed(),
            "Login page not displayed after sign out"
        );

        System.out.println(
            "TC_050 PASS - Sign out functionality verified successfully"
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
