
package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import PageObjects.Basepage;
import PageObjects.adminpage;

public class TC002_admin extends Basepage {

    @Test(groups= {"Regression" ,"Master"})
    public void verify_admin() {

        try {

            logger.info("Starting Admin test");

            adminpage page = new adminpage(driver);

            logger.info("Clicking Admin menu");
            page.clickadmin();

            logger.info("Clicking Add button");
            page.clickadd();

            // Step 5: Select User Role
            logger.info("Selecting User Role");
            page.selectuserrole("Admin");

            // Step 6: Enter Employee Name
            logger.info("Entering Employee Name");
            page.employee("Testrgozii  Emptvkmdz");

            // Step 7: Select User Status
            logger.info("Selecting User Status");
            page.selectuserstatus("Enabled");

            // Step 8: Enter Username
            logger.info("Entering Username");
            page.enterusername("testuser_auto01");

            // Step 9: Enter Password
            logger.info("Entering Password");
            page.enterpassword("Test@12345");

            // Step 10: Confirm Password
            logger.info("Entering Confirm Password");
            page.confirm("Test@12345");

            // Step 11: Save
            logger.info("Clicking Save button");
            page.clicksave();

            logger.info("Admin test actions executed successfully");

        } catch (Exception e) {

            logger.error("Admin test failed", e);

            Assert.fail("Admin test failed: " + e.getMessage(), e);
        }
    }
}
