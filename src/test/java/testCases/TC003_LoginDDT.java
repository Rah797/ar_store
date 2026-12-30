package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import PageObjects.Basepage;
import PageObjects.loginpage;
import utilities.DataProviders;

public class TC003_LoginDDT extends Basepage {

    @Test(dataProvider = "loginData", dataProviderClass = DataProviders.class,groups="Datadriven")
    public void verify_loginDDT(String uname, String pwd, String exp) {

        logger.info("***** Starting TC_003_LoginDDT ******");

        loginpage lp = new loginpage(driver);

        logger.info("Entering username");
        lp.username(uname);

        logger.info("Entering password");
        lp.password(pwd);

        logger.info("Clicking Login button");
        lp.clicklogin();

        boolean loginSuccess = lp.isLoginSuccessful();

        /* Data is valid   - login success - test pass
                             login failed  - test fail

           Data is invalid - login success - test fail
                             login failed  - test pass
        */

        String expected = exp.trim();

        if (expected.equalsIgnoreCase("Valid")) {
            Assert.assertTrue(loginSuccess, "Valid data, but login failed");
        } else if (expected.equalsIgnoreCase("Invalid")) {
            Assert.assertFalse(loginSuccess, "Invalid data, but login succeeded");
        } else {
            Assert.fail("Expected result must be Valid or Invalid, but found: '" + exp + "'");
        }

        logger.info("***** Finished TC_003_LoginDDT ******");
    }
}