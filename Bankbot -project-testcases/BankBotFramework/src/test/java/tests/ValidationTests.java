/* package tests;

import base.BaseTest;
import org.openqa.selenium.Alert;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.FundTransferPage;
import utilities.ConfigReader;

public class ValidationTests extends BaseTest {

    @Test
    public void validationTest() {

        LoginPage login = new LoginPage(driver);

        login.login(
                ConfigReader.getProperty("username"),
                ConfigReader.getProperty("password")
        );

        FundTransferPage transfer = new FundTransferPage(driver);

        // ❗ EMPTY FIELDS for validation
        transfer.transferFund("", "", "", "");

        String alertText = driver.switchTo().alert().getText();
        driver.switchTo().alert().accept();

        Assert.assertTrue(alertText.contains("please fill all fields"));
    }
   @Test
   public void validationTest() {

       LoginPage login = new LoginPage(driver);

       login.login(
               ConfigReader.getProperty("username"),
               ConfigReader.getProperty("password")
       );

       FundTransferPage transfer = new FundTransferPage(driver);

       // ⚠️ Ensure page is opened properly inside method
       transfer.transferFund("", "", "", "");

       Alert alert = driver.switchTo().alert();
       String alertText = alert.getText();
       alert.accept();

       Assert.assertTrue(alertText.toLowerCase().contains("fill"));
   }
   @Test
   public void validationTest() {

       LoginPage login = new LoginPage(driver);

       login.login(
               ConfigReader.getProperty("username"),
               ConfigReader.getProperty("password")
       );

       FundTransferPage transfer = new FundTransferPage(driver);

       // ✔️ ADD HERE (BEFORE ACTION)
       transfer.openFundTransferPage();

       // ✔️ THEN CALL ACTION
       transfer.transferFund("", "", "", "");

       String alertText = driver.switchTo().alert().getText();
       driver.switchTo().alert().accept();

       Assert.assertTrue(alertText.contains("please fill all fields"));
   }

    @Test
    public void validationTest() {

        LoginPage login = new LoginPage(driver);

        login.login(
                ConfigReader.getProperty("username"),
                ConfigReader.getProperty("password")
        );

        FundTransferPage transfer = new FundTransferPage(driver);

        transfer.openFundTransferPage();
        transfer.transferFund("", "", "", "");

        String alertText = driver.switchTo().alert().getText();

        // ✔️ ADD THIS LINE HERE
        System.out.println("Alert Message: " + alertText);

        driver.switchTo().alert().accept();

        Assert.assertTrue(alertText.contains("please fill all fields"));
    }
} */

package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CustomerPage;
import pages.LoginPage;
import utilities.ConfigReader;
import org.openqa.selenium.Alert;

public class ValidationTests extends BaseTest {

    // -------- 1. EMPTY FORM VALIDATION --------
    @Test(priority = 1)
    public void emptyCustomerFormValidationTest() {

        LoginPage login = new LoginPage(driver);

        login.login(
                ConfigReader.getProperty("username"),
                ConfigReader.getProperty("password")
        );

        CustomerPage customer = new CustomerPage(driver);

        customer.openNewCustomerPage();

        // ✔️ ACTION (this triggers alert)
        customer.submitEmptyCustomerForm();

        // ✔️ ADD THIS BLOCK HERE
        Alert alert = driver.switchTo().alert();
        String alertText = alert.getText();
        alert.accept();

        System.out.println(alertText);

        Assert.assertTrue(alertText.contains("fill"));
    }
    // -------- 2. NUMERIC FIELD VALIDATION --------
    /* @Test(priority = 2)
    public void numericFieldValidationTest() {

        LoginPage login = new LoginPage(driver);

        login.login(
                ConfigReader.getProperty("username"),
                ConfigReader.getProperty("password")
        );

        CustomerPage customer = new CustomerPage(driver);

        customer.openNewCustomerPage();

        customer.enterInvalidNumericData();

        Alert alert = driver.switchTo().alert();
        String msg = alert.getText();
        alert.accept();

        Assert.assertTrue(msg.toLowerCase().contains("characters"));
    }

    // -------- 3. FUTURE DOB VALIDATION --------
    @Test(priority = 3)
    public void futureDOBValidationTest() {

        LoginPage login = new LoginPage(driver);

        login.login(
                ConfigReader.getProperty("username"),
                ConfigReader.getProperty("password")
        );

        CustomerPage customer = new CustomerPage(driver);

        customer.openNewCustomerPage();

        // ✔️ THIS LINE STARTS VALIDATION ACTION
        customer.enterFutureDOB();

        // ✔️ ADD ALERT HANDLING HERE (IMPORTANT)
        Alert alert = driver.switchTo().alert();
        String msg = alert.getText();
        alert.accept();

        System.out.println(msg);

        Assert.assertTrue(msg.toLowerCase().contains("future"));
    } */
}