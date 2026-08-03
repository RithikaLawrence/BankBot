package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AccountPg;
import pages.LoginPg;

public class AccountTest extends BaseTest {

    @Test
    public void testCreateNewAccount() {
        // Step 1: Login to ParaBank
        LoginPg loginPg = new LoginPg(driver);
        loginPg.login("john", "demo");

        // Step 2: Open Account
        AccountPg accountPg = new AccountPg(driver);
        accountPg.clickOpenAccountMenu();
        accountPg.createAccount("SAVINGS");

        // Step 3: Verify Success
        Assert.assertTrue(driver.getPageSource().contains("Account Opened!"));
    }
}
