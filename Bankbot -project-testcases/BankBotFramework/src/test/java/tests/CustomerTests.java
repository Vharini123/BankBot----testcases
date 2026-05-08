/* package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CustomerPage;
import pages.LoginPage;
import utilities.ConfigReader;

public class CustomerTests extends BaseTest {

    @Test
    public void addCustomerTest() {

        LoginPage login =
                new LoginPage(driver);

        login.login(
                ConfigReader.getProperty("username"),
                ConfigReader.getProperty("password")
        );

        CustomerPage customer =
                new CustomerPage(driver);

        customer.createCustomer();

        Assert.assertTrue(
                driver.getPageSource()
                        .contains("Customer Registered Successfully"));
    }
} */

// CustomerTests.java

package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CustomerPage;
import pages.LoginPage;
import utilities.ConfigReader;

public class CustomerTests extends BaseTest {

    @Test(priority = 1)
    public void addCustomerTest() {

        LoginPage login =
                new LoginPage(driver);

        login.login(
                ConfigReader.getProperty("username"),
                ConfigReader.getProperty("password")
        );

        CustomerPage customer =
                new CustomerPage(driver);

        customer.createCustomer();

        Assert.assertTrue(
                driver.getPageSource()
                        .contains("Customer Registered Successfully")
        );
    }

   /* @Test(priority = 2)
    public void editCustomerTest() {

        LoginPage login =
                new LoginPage(driver);

        login.login(
                ConfigReader.getProperty("username"),
                ConfigReader.getProperty("password")
        );

        CustomerPage customer =
                new CustomerPage(driver);

        customer.editCustomer();

        String page =
                driver.getPageSource();

        Assert.assertTrue(
                page.contains("Customer details updated Successfully")
                        || page.contains("Successfully")
        );
    }

    @Test(priority = 3)
    public void duplicateEmailTest() {

        LoginPage login =
                new LoginPage(driver);

        login.login(
                ConfigReader.getProperty("username"),
                ConfigReader.getProperty("password")
        );

        CustomerPage customer =
                new CustomerPage(driver);

        customer.createCustomerWithDuplicateEmail();

        String page =
                driver.getPageSource();

        Assert.assertTrue(
                page.contains("Email Address Already Exist")
                        || page.contains("already exist")
                        || page.contains("already registered")
        );
    }
   @Test(priority = 2)
   public void editCustomerTest() {

       LoginPage login = new LoginPage(driver);

       login.login(
               ConfigReader.getProperty("username"),
               ConfigReader.getProperty("password")
       );

       CustomerPage customer = new CustomerPage(driver);

       // Assume this method updates address or details
       customer.editCustomer();

       Assert.assertTrue(
               driver.getPageSource()
                       .contains("Customer details updated Successfully")
       );
   } */
    @Test(priority = 2)
    public void newCustomerPageLoadTest() {

        LoginPage login = new LoginPage(driver);

        login.login(
                ConfigReader.getProperty("username"),
                ConfigReader.getProperty("password")
        );

        CustomerPage customer = new CustomerPage(driver);

        customer.openNewCustomerPage();

        Assert.assertTrue(
                driver.getPageSource().contains("Add New Customer"),
                "New Customer page did not load properly"
        );
    }
}