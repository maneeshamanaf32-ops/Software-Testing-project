
package camerin_batch_hub;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

public class admin_slots {

    // Create object of the common admin class
    admin common = new admin();

    WebDriver driver;

    // SETUP
    @BeforeClass
    public void setup() {

        common.startApplication();

        driver = common.getDriver();

        System.out.println("Slots testing started");
    }

    // TC_001 - Verify Slots Navigation
    @Test(priority = 1)
    public void TC_001_VerifySlotsNavigation() {

        common.clickElement(common.slotsTab);

        Assert.assertTrue(
                common.verifyElement(
                        By.xpath("//main//*[normalize-space()='Faculty']")),
                "Slots page is not displayed");

        System.out.println("TC_001 PASS - Slots page displayed");
    }

    // CLOSE BROWSER
    @AfterClass
    public void closeBrowser() {

        common.closeBrowser();
    }
}
