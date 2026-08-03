package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.LoginPg;

public class LoginTest extends BaseTest {

    @DataProvider(name = "loginData")
    public Object[][] getData() {
        return new Object[][]{
                {"john", "demo"}, // ParaBank default valid account
                {"invalidUser", "invalidPass"}
        };
    }

    @Test(dataProvider = "loginData")
    public void testLogin(String user, String pass) {
        LoginPg loginPg = new LoginPg(driver);
        loginPg.login(user, pass);

        if (user.equals("invalidUser")) {
            Assert.assertTrue(loginPg.getErrorText().contains("could not be verified"));
        } else {
            // Valid login verification
            Assert.assertTrue(driver.getTitle().contains("ParaBank | Accounts Overview"));
        }
    }
}
