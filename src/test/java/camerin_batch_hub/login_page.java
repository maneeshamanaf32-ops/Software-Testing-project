
package camerin_batch_hub;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;

public class login_page {

    WebDriver driver;

    @BeforeMethod
    public void setup() throws InterruptedException {

        // Launch Edge browser
        driver = new EdgeDriver();

        driver.manage().window().maximize();

        // Open Batch Hub
        driver.get("https://batch-hub-kappa.vercel.app/");

        Thread.sleep(2000);
    }

    // TC_01: Verify URL and website loading
    @Test(priority = 1)
    public void verifyWebsiteLoading() throws InterruptedException {

        Thread.sleep(3000);

        Assert.assertEquals(
            driver.getCurrentUrl(),
            "https://batch-hub-kappa.vercel.app/"
        );

        System.out.println("TC_01: Website opened successfully");
    }

    // TC_02: Login with valid username and password
    @Test(priority = 2)
    public void verifyValidLogin() throws InterruptedException {

        driver.findElement(
            By.xpath("//input[@placeholder='Username']")
        ).sendKeys("lead");

        Thread.sleep(1000);

        driver.findElement(
            By.xpath("//input[@placeholder='Password']")
        ).sendKeys("1234567890!@");

        Thread.sleep(1000);

        driver.findElement(
            By.xpath("//button[normalize-space()='Sign in']")
        ).click();

        WebDriverWait wait = new WebDriverWait(
            driver, Duration.ofSeconds(15)
        );

        WebElement overview = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[normalize-space()='Overview']")
            )
        );

        Assert.assertTrue(overview.isDisplayed());

        System.out.println("TC_02: Valid login successful");
    }

    // TC_03: Login with invalid username and password
    @Test(priority = 3)
    public void verifyInvalidUsernameAndPassword() throws InterruptedException {

        driver.findElement(
            By.xpath("//input[@placeholder='Username']")
        ).sendKeys("1234aaaa");

        Thread.sleep(1000);

        driver.findElement(
            By.xpath("//input[@placeholder='Password']")
        ).sendKeys("aaaaaa");

        Thread.sleep(1000);

        driver.findElement(
            By.xpath("//button[normalize-space()='Sign in']")
        ).click();

        Thread.sleep(2000);

        Assert.assertTrue(
            driver.findElement(
                By.xpath("//button[normalize-space()='Sign in']")
            ).isDisplayed()
        );

        System.out.println("TC_03: Invalid login rejected");
    }

    // TC_04: Login with invalid username and valid password
    @Test(priority = 4)
    public void verifyInvalidUsername() throws InterruptedException {

        driver.findElement(
            By.xpath("//input[@placeholder='Username']")
        ).sendKeys("amhagkk");

        Thread.sleep(1000);

        driver.findElement(
            By.xpath("//input[@placeholder='Password']")
        ).sendKeys("1234567890!@");

        Thread.sleep(1000);

        driver.findElement(
            By.xpath("//button[normalize-space()='Sign in']")
        ).click();

        Thread.sleep(2000);

        Assert.assertTrue(
            driver.findElement(
                By.xpath("//button[normalize-space()='Sign in']")
            ).isDisplayed()
        );

        System.out.println("TC_04: Invalid username rejected");
    }

    // TC_05: Login with valid username and invalid password
    @Test(priority = 5)
    public void verifyInvalidPassword() throws InterruptedException {

        driver.findElement(
            By.xpath("//input[@placeholder='Username']")
        ).sendKeys("lead");

        Thread.sleep(1000);

        driver.findElement(
            By.xpath("//input[@placeholder='Password']")
        ).sendKeys("1234578");

        Thread.sleep(1000);

        driver.findElement(
            By.xpath("//button[normalize-space()='Sign in']")
        ).click();

        Thread.sleep(2000);

        Assert.assertTrue(
            driver.findElement(
                By.xpath("//button[normalize-space()='Sign in']")
            ).isDisplayed()
        );

        System.out.println("TC_05: Invalid password rejected");
    }

    // TC_06: Verify signup with blank fields
    @Test(priority = 6)
    public void verifyBlankLogin() throws InterruptedException {

        driver.findElement(
            By.xpath("//button[normalize-space()='Sign in']")
        ).click();

        Thread.sleep(2000);

        Assert.assertTrue(
            driver.findElement(
                By.xpath("//input[@placeholder='Username']")
            ).isDisplayed()
        );

        System.out.println("TC_06: Blank login checked");
    }

    // TC_07: Open Forgot Password page
    @Test(priority = 7)
    public void verifyForgotPassword() throws InterruptedException {

        driver.findElement(
            By.xpath("//button[normalize-space()='Forgot password?']")
        ).click();

        Thread.sleep(2000);

        WebElement heading = driver.findElement(
            By.xpath("//h1[normalize-space()='Forgot password']")
        );

        Assert.assertTrue(heading.isDisplayed());

        System.out.println("TC_07: Forgot Password page opened");
    }

    // TC_08: Enter valid username
    @Test(priority = 8)
    public void verifyValidForgotPassword() throws InterruptedException {

        driver.findElement(
            By.xpath("//button[normalize-space()='Forgot password?']")
        ).click();

        Thread.sleep(1000);

        driver.findElement(
            By.xpath("//input[@placeholder='Username']")
        ).sendKeys("lead");

        Thread.sleep(1000);

        driver.findElement(
            By.xpath("//button[contains(.,'Send request')]")
        ).click();

        Thread.sleep(2000);

        System.out.println("TC_08: Valid username request submitted");
    }

    // TC_09: Enter invalid username
    @Test(priority = 9)
    public void verifyInvalidForgotUsername() throws InterruptedException {

        driver.findElement(
            By.xpath("//button[normalize-space()='Forgot password?']")
        ).click();

        Thread.sleep(1000);

        driver.findElement(
            By.xpath("//input[@placeholder='Username']")
        ).sendKeys("name@123");

        Thread.sleep(1000);

        driver.findElement(
            By.xpath("//button[contains(.,'Send request')]")
        ).click();

        Thread.sleep(2000);

        System.out.println("TC_09: Invalid username request checked");
    }

    // TC_10: Submit empty username
    @Test(priority = 10)
    public void verifyEmptyForgotUsername() throws InterruptedException {

        driver.findElement(
            By.xpath("//button[normalize-space()='Forgot password?']")
        ).click();

        Thread.sleep(1000);

        driver.findElement(
            By.xpath("//button[contains(.,'Send request')]")
        ).click();

        Thread.sleep(2000);

        System.out.println("TC_10: Empty username request checked");
    }

    // TC_11: Back to Sign In
    @Test(priority = 11)
    public void verifyBackToSignIn() throws InterruptedException {

        driver.findElement(
            By.xpath("//button[normalize-space()='Forgot password?']")
        ).click();

        Thread.sleep(1000);

        driver.findElement(
            By.xpath("//*[contains(text(),'Back to sign in')]")
        ).click();

        Thread.sleep(2000);

        WebElement signIn = driver.findElement(
            By.xpath("//button[normalize-space()='Sign in']")
        );

        Assert.assertTrue(signIn.isDisplayed());

        System.out.println("TC_11: Back to Sign In successful");
    }

    // TC_12: Submit request multiple times
    @Test(priority = 12)
    public void verifyMultipleForgotPasswordRequests() throws InterruptedException {

        driver.findElement(
            By.xpath("//button[normalize-space()='Forgot password?']")
        ).click();

        Thread.sleep(1000);

        WebElement username = driver.findElement(
            By.xpath("//input[@placeholder='Username']")
        );

        username.sendKeys("lead");

        Thread.sleep(1000);

        WebElement sendRequest = driver.findElement(
            By.xpath("//button[contains(.,'Send request')]")
        );

        for (int i = 1; i <= 3; i++) {

            sendRequest.click();

            Thread.sleep(1500);

            System.out.println(
                "Password request attempt: " + i
            );
        }
    }

    @AfterMethod
    public void closeBrowser() {

        if (driver != null) {
            driver.quit();
        }
    }
}
