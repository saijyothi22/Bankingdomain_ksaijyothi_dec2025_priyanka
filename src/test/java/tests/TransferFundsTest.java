package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import pages.TransferFundsPage;

public class TransferFundsTest extends BaseTest {

    @Test
    public void verifyFundTransfer() {

        LoginPage login = new LoginPage(driver);
        login.login("sai","test");

        TransferFundsPage transfer =
                new TransferFundsPage(driver);

        transfer.transferAmount("500");

        Assert.assertTrue(
                driver.getPageSource()
                        .contains("Transfer Complete"));
    }
}