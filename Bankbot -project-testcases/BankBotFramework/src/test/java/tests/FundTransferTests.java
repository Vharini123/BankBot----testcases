 package tests;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.FundTransferPage;
import pages.LoginPage;
import utilities.ConfigReader;

public class FundTransferTests extends BaseTest {

    @Test
    public void transferFundTest() {

        LoginPage login = new LoginPage(driver);

        login.login(
                ConfigReader.getProperty("username"),
                ConfigReader.getProperty("password")
        );

        FundTransferPage transfer = new FundTransferPage(driver);

        transfer.transferFund(
                "12345",
                "54321",
                "500",
                "Test Transfer"
        );
    }
}

