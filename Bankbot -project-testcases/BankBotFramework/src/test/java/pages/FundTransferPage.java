/* package pages;

import base.BasePage;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class FundTransferPage extends BasePage {

    public FundTransferPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(linkText = "Fund Transfer")
    WebElement fundTransferLink;

    @FindBy(name = "payersaccount")
    WebElement payerAccount;

    @FindBy(name = "payeeaccount")
    WebElement payeeAccount;

    @FindBy(name = "ammount")
    WebElement amount;

    @FindBy(name = "desc")
    WebElement description;

    @FindBy(name = "AccSubmit")
    WebElement submitBtn;

     public void transferFund(String payer,
                             String payee) {

        JavascriptExecutor js =
                (JavascriptExecutor) driver;

        // Scroll to Fund Transfer link
        js.executeScript(
                "arguments[0].scrollIntoView(true);",
                fundTransferLink
        );

        // Click using JavaScript
        js.executeScript(
                "arguments[0].click();",
                fundTransferLink
        );

        // Fill form
        typeText(payerAccount, "12345");

        typeText(payeeAccount, "54321");

        typeText(amount, "1000");

        typeText(description,
                "Test Transfer");

        // Click submit
        clickElement(submitBtn);
    }

    public void transferFund(String payer,
                             String payee,
                             String amt,
                             String desc) {

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript("arguments[0].scrollIntoView(true);", fundTransferLink);
        js.executeScript("arguments[0].click();", fundTransferLink);

        typeText(payerAccount, payer);
        typeText(payeeAccount, payee);
        typeText(amount, amt);
        typeText(description, desc);

        clickElement(submitBtn);
    }
} */


package pages;

import base.BasePage;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

 public class FundTransferPage extends BasePage {

     public FundTransferPage(WebDriver driver) {
         super(driver);
     }

     @FindBy(linkText = "Fund Transfer")
     WebElement fundTransferLink;

     @FindBy(name = "payersaccount")
     WebElement payerAccount;

     @FindBy(name = "payeeaccount")
     WebElement payeeAccount;

     @FindBy(name = "ammount")
     WebElement amountField;

     @FindBy(name = "desc")
     WebElement description;

     @FindBy(name = "AccSubmit")
     WebElement submitBtn;


     public void openFundTransferPage() {
         jsClick(fundTransferLink);
     }

     public void transferFund(String payer,
                              String payee,
                              String amt,
                              String desc) {

         JavascriptExecutor js = (JavascriptExecutor) driver;

         js.executeScript("arguments[0].scrollIntoView(true);", fundTransferLink);
         js.executeScript("arguments[0].click();", fundTransferLink);

         typeText(payerAccount, payer);
         typeText(payeeAccount, payee);
         typeText(amountField, amt);
         typeText(description, desc);

         clickElement(submitBtn);
     }
 }
