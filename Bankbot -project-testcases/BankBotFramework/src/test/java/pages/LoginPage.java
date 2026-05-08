/*package pages;

import base.BasePage;
import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(name = "uid")
    WebElement userId;

    @FindBy(name = "password")
    WebElement password;

    @FindBy(name = "btnLogin")
    WebElement loginBtn;

    @FindBy(linkText = "Log out")
    WebElement logoutBtn;

    public void login(String uid, String pass) {

        userId.sendKeys(uid);
        password.sendKeys(pass);
        loginBtn.click();
    }

    public boolean isLoginSuccessful() {

        try {
            return logoutBtn.isDisplayed();
        }
        catch (Exception e) {
            return false;
        }
    }

    public String getAlertText() {

        try {

            Alert alert = driver.switchTo().alert();

            String text = alert.getText();

            alert.accept();

            return text;
        }
        catch (Exception e) {
            return "";
        }
    }
} */

package pages;

import base.BasePage;
import org.openqa.selenium.Alert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(name = "uid")
    WebElement userId;

    @FindBy(name = "password")
    WebElement password;

    @FindBy(name = "btnLogin")
    WebElement loginBtn;

    @FindBy(linkText = "Log out")
    WebElement logoutLink;

    public void login(String username,
                      String pass) {

        waitForElement(userId);
        waitForElement(password);

        userId.clear();
        password.clear();

        typeText(userId, username);
        typeText(password, pass);

        clickElement(loginBtn);
    }

    public void logout() {

        JavascriptExecutor js =
                (JavascriptExecutor) driver;

        js.executeScript(
                "arguments[0].scrollIntoView(true);",
                logoutLink
        );

        js.executeScript(
                "arguments[0].click();",
                logoutLink
        );

        // Handle logout alert
        Alert alert = driver.switchTo().alert();
        alert.accept();
    }

}