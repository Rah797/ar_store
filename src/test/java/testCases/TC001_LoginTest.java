
package testCases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.testng.Assert;
import org.testng.annotations.Test;

import PageObjects.Basepage;
import PageObjects.loginpage;

public class TC001_LoginTest extends Basepage {

    @Test(groups={"Sanity","Master"})
    public void verify_loginpage() {

        try {

            logger.info("Starting login test");

            loginpage lp = new loginpage(driver);

            logger.info("Entering username");
            lp.username("Admin");

            logger.info("Entering password");
            lp.password("admin123");

            logger.info("Clicking Login button");
            lp.clicklogin();

            WebDriverWait wait =
                    new WebDriverWait(driver, Duration.ofSeconds(30));

            wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.xpath("//span[normalize-space()='Admin']")
                    )
            );

            logger.info("Login successful");
            logger.info("Dashboard loaded successfully");

        } catch (Exception e) {

            logger.error("Login test failed", e);

            Assert.fail("Login test failed: " + e.getMessage(), e);
        }
    }
}
