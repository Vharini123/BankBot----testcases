/* package pages;

import org.openqa.selenium.*;
        import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AccountPage {

    WebDriver driver;

    public AccountPage(WebDriver driver) {

        this.driver = driver;

        PageFactory.initElements(driver, this);
    }

    @FindBy(linkText = "New Account")
    WebElement newAccount;

    @FindBy(name = "cusid")
    WebElement customerId;

    @FindBy(name = "inideposit")
    WebElement deposit;

    @FindBy(name = "button2")
    WebElement submit;

    public void createAccount(String custId) {

        newAccount.click();

        customerId.sendKeys(custId);

        deposit.sendKeys("5000");

        submit.click();
    }
} */

 package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

/* public class AccountPage extends BasePage {

    public AccountPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(linkText = "New Account")
    WebElement newAccountLink;

    @FindBy(name = "cusid")
    WebElement customerId;

    @FindBy(name = "selaccount")
    WebElement accountType;

    @FindBy(name = "inideposit")
    WebElement deposit;

    @FindBy(name = "button2")
    WebElement submitBtn;

    @FindBy(linkText = "Edit Account")
    WebElement editAccountLink;

    @FindBy(name = "accountno")
    WebElement accountNo;

    @FindBy(name = "AccSubmit")
    WebElement editSubmitBtn;

    public void createAccount(String custId) {

        clickElement(newAccountLink);

        typeText(customerId, custId);

        Select select =
                new Select(accountType);

        select.selectByVisibleText("Savings");

        typeText(deposit, "5000");

        clickElement(submitBtn);
    }

    public void editAccount() {

        clickElement(editAccountLink);

        typeText(accountNo, "123456");

        clickElement(editSubmitBtn);
    }
    public void openNewAccountPage() {
        driver.findElement(By.linkText("New Account")).click();
    }
} */

public class AccountPage extends BasePage {

    public AccountPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(linkText = "New Account")
    WebElement newAccountLink;

    @FindBy(name = "cusid")
    WebElement customerId;

    @FindBy(name = "selaccount")
    WebElement accountType;

    @FindBy(name = "inideposit")
    WebElement deposit;

    @FindBy(name = "button2")
    WebElement submitBtn;

    @FindBy(linkText = "Edit Account")
    WebElement editAccountLink;

    @FindBy(name = "accountno")
    WebElement accountNo;

    @FindBy(name = "AccSubmit")
    WebElement editSubmitBtn;

    public void createAccount(String custId) {

        clickElement(newAccountLink);

        typeText(customerId, custId);

        Select select = new Select(accountType);
        select.selectByVisibleText("Savings");

        typeText(deposit, "5000");

        clickElement(submitBtn);
    }

    public void editAccount() {

        clickElement(editAccountLink);

        typeText(accountNo, "123456");

        clickElement(editSubmitBtn);
    }

    // ✔ FIXED METHOD
    public void openNewAccountPage() {
        clickElement(newAccountLink);
    }
}