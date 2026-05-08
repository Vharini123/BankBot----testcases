/* package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import utilities.ConfigReader;

public class LoginTests extends BaseTest {

    @Test
    public void validLoginTest() {

        LoginPage login =
                new LoginPage(driver);

        login.login(
                ConfigReader.getProperty("username"),
                ConfigReader.getProperty("password")
        );

        Assert.assertTrue(
                driver.getPageSource()
                        .contains("Manager")
        );
    }

    @Test
    public void invalidLoginTest() {

        LoginPage login =
                new LoginPage(driver);

        login.login(
                "wronguser",
                "wrongpass"
        );

        Assert.assertTrue(
                driver.getCurrentUrl().contains("login")
        );
    }

    @Test
    public void logoutTest() {

        LoginPage login =
                new LoginPage(driver);

        login.login(
                ConfigReader.getProperty("username"),
                ConfigReader.getProperty("password")
        );

        login.logout();

        Assert.assertTrue(
                driver.getCurrentUrl()
                        .contains("login")
        );
    }

    @Test
    public void blankLoginTest() {

        LoginPage login =
                new LoginPage(driver);

        login.login("", "");

        Assert.assertTrue(
                driver.getCurrentUrl().contains("login")
        );
    }
}  */

package tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTests extends BaseTest {

    @Test(priority = 1)
    public void validLoginTest() {

        LoginPage login =
                new LoginPage(driver);

        login.login("mngr660803", "UhajemA");

        Assert.assertTrue(
                driver.getCurrentUrl().contains("Managerhomepage")
        );
    }



    @Test(priority = 3)
    public void logoutTest() {

        LoginPage login =
                new LoginPage(driver);

        login.login("mngr660803", "UhajemA");

        login.logout();

        Assert.assertTrue(
                driver.getTitle().contains("Guru99 Bank")
        );
    }

}