package pages;

import base.BasePg;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CustomerPg extends BasePg {

    public CustomerPg(WebDriver driver) {
        super(driver);
    }

    @FindBy(linkText = "Register")
    WebElement registerMenu;

    @FindBy(id = "customer.firstName")
    WebElement fName;

    @FindBy(id = "customer.lastName")
    WebElement lName;

    @FindBy(id = "customer.address.street")
    WebElement street;

    @FindBy(id = "customer.address.city")
    WebElement city;

    @FindBy(id = "customer.address.state")
    WebElement state;

    @FindBy(id = "customer.address.zipCode")
    WebElement zipCode;

    @FindBy(id = "customer.ssn")
    WebElement ssn;

    @FindBy(id = "customer.username")
    WebElement username;

    @FindBy(id = "customer.password")
    WebElement password;

    @FindBy(id = "repeatedPassword")
    WebElement confirmPassword;

    @FindBy(xpath = "//input[@value='Register']")
    WebElement registerBtn;

    public void clickRegisterMenu() {
        waitAndClick(registerMenu);
    }

    public void registerNewCustomer(String first, String last, String str, String cty, String st, String zip, String sn, String usr, String pwd) {
        waitAndSendKeys(fName, first);
        waitAndSendKeys(lName, last);
        waitAndSendKeys(street, str);
        waitAndSendKeys(city, cty);
        waitAndSendKeys(state, st);
        waitAndSendKeys(zipCode, zip);
        waitAndSendKeys(ssn, sn);
        waitAndSendKeys(username, usr);
        waitAndSendKeys(password, pwd);
        waitAndSendKeys(confirmPassword, pwd);
        waitAndClick(registerBtn);
    }
}
