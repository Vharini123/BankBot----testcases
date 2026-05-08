/* package tests;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.AccountPage;
import pages.LoginPage;
import utilities.ConfigReader;

public class AccountTests extends BaseTest {

    @Test
    public void createAccountTest() {

        LoginPage login =
                new LoginPage(driver);

        login.login(
                ConfigReader.getProperty("username"),
                ConfigReader.getProperty("password")
        );

        AccountPage account =
                new AccountPage(driver);

        account.createAccount("12345");
    }
}  */

package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AccountPage;
import pages.LoginPage;
import utilities.ConfigReader;

public class AccountTests extends BaseTest {

    @Test
    public void createAccountTest() {

        LoginPage login =
                new LoginPage(driver);

        login.login(
                ConfigReader.getProperty("username"),
                ConfigReader.getProperty("password")
        );

        AccountPage account =
                new AccountPage(driver);

        account.createAccount("12345");
    }

   /* @Test(priority = 2)
    public void verifyAccountListingTest() {

        LoginPage login =
                new LoginPage(driver);

        login.login(
                ConfigReader.getProperty("username"),
                ConfigReader.getProperty("password")
        );

        AccountPage account =
                new AccountPage(driver);

        account.createAccount("12345");

        String pageText =
                driver.getPageSource();

        Assert.assertTrue(
                pageText.contains("Account Generated Successfully")
                        || pageText.contains("Account ID")
                        || pageText.contains("Current Amount")
        );
    }


    @Test(priority = 3)
    public void editAccountTest() {

        LoginPage login =
                new LoginPage(driver);

        login.login(
                ConfigReader.getProperty("username"),
                ConfigReader.getProperty("password")
        );

        AccountPage account =
                new AccountPage(driver);

        account.editAccount();

        String pageText =
                driver.getPageSource();

        Assert.assertTrue(
                pageText.contains("Account details updated Successfully")
                        || pageText.contains("updated Successfully")
                        || pageText.contains("Account No")
        );
    }


    @Test(priority = 4)
    public void invalidCustomerIdTest() {

        LoginPage login =
                new LoginPage(driver);

        login.login(
                ConfigReader.getProperty("username"),
                ConfigReader.getProperty("password")
        );

        AccountPage account =
                new AccountPage(driver);

        account.createAccount("999999");

        // handle alert if present
        try {

            String alertText =
                    driver.switchTo().alert().getText();

            Assert.assertTrue(
                    alertText.contains("Customer does not exist")
                            || alertText.contains("invalid")
                            || alertText.contains("Customer")
            );

            driver.switchTo().alert().accept();

        } catch (Exception e) {

            String pageText =
                    driver.getPageSource();

            Assert.assertTrue(
                    pageText.contains("Customer does not exist")
                            || pageText.contains("invalid")
                            || pageText.contains("not exist")
            );
        }
    } */

    @Test(priority = 2)
    public void accountPageLoadTest() {

        LoginPage login = new LoginPage(driver);

        login.login(
                ConfigReader.getProperty("username"),
                ConfigReader.getProperty("password")
        );

        AccountPage account = new AccountPage(driver);

        account.openNewAccountPage();

        Assert.assertTrue(
                driver.getPageSource().contains("Add new account form"),
                "Account page did not load properly"
        );
    }
}