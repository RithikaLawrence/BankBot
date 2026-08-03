package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CustomerPg;

public class CustomerTest extends BaseTest {

    @Test
    public void testCreateNewCustomer() {
        CustomerPg customerPg = new CustomerPg(driver);
        customerPg.clickRegisterMenu();

        // Generates a random username to avoid duplicate user error
        String dynamicUser = "User" + System.currentTimeMillis();

        customerPg.registerNewCustomer(
                "Automation", "Tester", "123 Main St", "Chennai",
                "TN", "600001", "123-456-7890", dynamicUser, "Test@123"
        );

        // Verification
        Assert.assertTrue(driver.getPageSource().contains("Your account was created successfully"));
    }
}