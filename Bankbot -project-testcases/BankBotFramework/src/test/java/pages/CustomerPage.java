/* package pages;

import org.openqa.selenium.*;
        import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CustomerPage {

    WebDriver driver;

    public CustomerPage(WebDriver driver) {

        this.driver = driver;

        PageFactory.initElements(driver, this);
    }

    @FindBy(linkText = "New Customer")
    WebElement newCustomer;

    @FindBy(name = "name")
    WebElement customerName;

    @FindBy(name = "rad1")
    WebElement gender;

    @FindBy(name = "dob")
    WebElement dob;

    @FindBy(name = "addr")
    WebElement address;

    @FindBy(name = "city")
    WebElement city;

    @FindBy(name = "state")
    WebElement state;

    @FindBy(name = "pinno")
    WebElement pin;

    @FindBy(name = "telephoneno")
    WebElement phone;

    @FindBy(name = "emailid")
    WebElement email;

    @FindBy(name = "password")
    WebElement password;

    @FindBy(name = "sub")
    WebElement submitBtn;

    public void createCustomer() {

        newCustomer.click();

        customerName.sendKeys("Harini");

        gender.click();

        dob.sendKeys("10-10-2000");

        address.sendKeys("Chennai");

        city.sendKeys("Chennai");

        state.sendKeys("Tamil Nadu");

        pin.sendKeys("600001");

        phone.sendKeys("9876543210");

        email.sendKeys("harini" + System.currentTimeMillis() + "@gmail.com");

        password.sendKeys("test123");

        submitBtn.click();
    }
} */

// CustomerPage.java

/* package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CustomerPage extends BasePage {

    public CustomerPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(linkText = "New Customer")
    WebElement newCustomerLink;

    @FindBy(name = "name")
    WebElement customerName;

    @FindBy(name = "rad1")
    WebElement gender;

    @FindBy(name = "dob")
    WebElement dob;

    @FindBy(name = "addr")
    WebElement address;

    @FindBy(name = "city")
    WebElement city;

    @FindBy(name = "state")
    WebElement state;

    @FindBy(name = "pinno")
    WebElement pin;

    @FindBy(name = "telephoneno")
    WebElement phone;

    @FindBy(name = "emailid")
    WebElement email;

    @FindBy(name = "password")
    WebElement password;

    @FindBy(name = "sub")
    WebElement submitBtn;

    @FindBy(linkText = "Edit Customer")
    WebElement editCustomerLink;

    @FindBy(name = "cusid")
    WebElement customerId;

    @FindBy(name = "AccSubmit")
    WebElement editSubmitBtn;

    @FindBy(name = "addr")
    WebElement editAddress;

    @FindBy(name = "sub")
    WebElement updateBtn;

    public void createCustomer() {

        clickElement(newCustomerLink);

        typeText(customerName, "Harini");

        clickElement(gender);

        typeText(dob, "01011999");

        typeText(address, "Karur");

        typeText(city, "Karur");

        typeText(state, "Tamil Nadu");

        typeText(pin, "639001");

        typeText(phone, "9876543210");

        typeText(email,
                "harini" + System.currentTimeMillis() + "@gmail.com");

        typeText(password, "test123");

        clickElement(submitBtn);
    }

     public void editCustomer() {

        clickElement(editCustomerLink);

        // use existing customer id
        typeText(customerId, "57191");

        clickElement(editSubmitBtn);

        editAddress.clear();

        typeText(editAddress, "Updated Address Chennai");

        clickElement(updateBtn);
    }

    public void editCustomer() {
        driver.findElement(By.linkText("Edit Customer")).click();

        driver.findElement(By.name("addr")).clear();
        driver.findElement(By.name("addr")).sendKeys("Chennai Updated");

        driver.findElement(By.name("sub")).click();
    }

    public void createCustomerWithDuplicateEmail() {

        clickElement(newCustomerLink);

        typeText(customerName, "Harini");

        clickElement(gender);

        typeText(dob, "01011999");

        typeText(address, "Karur");

        typeText(city, "Karur");

        typeText(state, "Tamil Nadu");

        typeText(pin, "639001");

        typeText(phone, "9876543210");

        // existing email only
        typeText(email, "test@gmail.com");

        typeText(password, "test123");

        clickElement(submitBtn);
    }
} */


package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CustomerPage extends BasePage {

    public CustomerPage(WebDriver driver) {
        super(driver);
    }

    // ---------- Locators ----------

    @FindBy(linkText = "New Customer")
    WebElement newCustomerLink;

    @FindBy(name = "name")
    WebElement customerName;

    @FindBy(name = "rad1")
    WebElement gender;

    @FindBy(name = "dob")
    WebElement dob;

    @FindBy(name = "addr")
    WebElement address;

    @FindBy(name = "city")
    WebElement city;

    @FindBy(name = "state")
    WebElement state;

    @FindBy(name = "pinno")
    WebElement pin;

    @FindBy(name = "telephoneno")
    WebElement phone;

    @FindBy(name = "emailid")
    WebElement email;

    @FindBy(name = "password")
    WebElement password;

    @FindBy(name = "sub")
    WebElement submitBtn;

    @FindBy(linkText = "Edit Customer")
    WebElement editCustomerLink;

    @FindBy(name = "cusid")
    WebElement customerId;

    @FindBy(name = "addr")
    WebElement editAddress;

    @FindBy(name = "AccSubmit")
    WebElement updateBtn;

    // ---------- CREATE CUSTOMER ----------

    public void createCustomer() {

        clickElement(newCustomerLink);

        typeText(customerName, "Harini");
        clickElement(gender);
        typeText(dob, "01011999");

        typeText(address, "Karur");
        typeText(city, "Karur");
        typeText(state, "Tamil Nadu");

        typeText(pin, "639001");
        typeText(phone, "9876543210");

        typeText(email, "harini" + System.currentTimeMillis() + "@gmail.com");

        typeText(password, "test123");

        clickElement(submitBtn);
    }

    // ---------- EDIT CUSTOMER ----------

    /*public void editCustomer() {

        clickElement(editCustomerLink);

        typeText(customerId, "57191");

        clickElement(submitBtn);

        editAddress.clear();
        typeText(editAddress, "Chennai Updated");

        clickElement(updateBtn);
    } */
    public void editCustomer() {

        clickElement(editCustomerLink);

        typeText(customerId, "57191");

        clickElement(submitBtn);

        // IMPORTANT: wait for form to load properly
        waitForElement(editAddress);

        editAddress.clear();
        editAddress.sendKeys("Chennai Updated");

        clickElement(submitBtn);
    }

    // ---------- DUPLICATE EMAIL ----------

    public void createCustomerWithDuplicateEmail() {

        clickElement(newCustomerLink);

        typeText(customerName, "Harini");
        clickElement(gender);
        typeText(dob, "01011999");

        typeText(address, "Karur");
        typeText(city, "Karur");
        typeText(state, "Tamil Nadu");

        typeText(pin, "639001");
        typeText(phone, "9876543210");

        typeText(email, "test@gmail.com"); // duplicate email

        typeText(password, "test123");

        clickElement(submitBtn);
    }
    public void openNewCustomerPage() {
        clickElement(newCustomerLink);
    }
    public void enterInvalidNumericData() {

        typeText(customerName, "12345");   // invalid
        clickElement(gender);
        typeText(dob, "01011999");

        typeText(address, "Test");
        typeText(city, "Test");
        typeText(state, "Test");

        typeText(pin, "ABCDEF");  // invalid numeric
        typeText(phone, "XYZ123"); // invalid numeric

        typeText(email, "test@gmail.com");
        typeText(password, "test123");

        clickElement(submitBtn);
    }
    public void enterFutureDOB() {

        typeText(customerName, "TestUser");
        clickElement(gender);

        typeText(dob, "01012030"); // future date

        typeText(address, "Test");
        typeText(city, "Test");
        typeText(state, "Test");

        typeText(pin, "123456");
        typeText(phone, "9876543210");

        typeText(email, "test" + System.currentTimeMillis() + "@gmail.com");
        typeText(password, "test123");

        clickElement(submitBtn);
    }
    public void submitEmptyCustomerForm() {
        clickElement(submitBtn);
    }
}