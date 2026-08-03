package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.FundTransferPg;
import pages.LoginPg;

public class FundTransferTest extends BaseTest {

    @Test
    public void testFundTransfer() {
        // Step 1: Login to ParaBank
        LoginPg loginPg = new LoginPg(driver);
        loginPg.login("john", "demo");

        // Step 2: Transfer Funds
        FundTransferPg transferPg = new FundTransferPg(driver);
        transferPg.clickTransferMenu();
        transferPg.transferFunds("100"); // Transfer $100

        // Step 3: Verify Success
        Assert.assertTrue(driver.getPageSource().contains("Transfer Complete!"));
    }
}