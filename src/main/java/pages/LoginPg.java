package pages;

import base.BasePg;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPg extends BasePg {

    public LoginPg(WebDriver driver) {
        super(driver);
    }

    // ParaBank Locators
    @FindBy(name = "username")
    WebElement userEle;

    @FindBy(name = "password")
    WebElement passEle;

    @FindBy(xpath = "//input[@value='Log In']")
    WebElement loginBtn;

    @FindBy(xpath = "//p[@class='error']")
    WebElement errorMsg;

    public void login(String user, String pass) {
        waitAndSendKeys(userEle, user);
        waitAndSendKeys(passEle, pass);
        waitAndClick(loginBtn);
    }

    public String getErrorText() {
        return errorMsg.getText();
    }
}