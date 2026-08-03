package pages;

import base.BasePg;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class AccountPg extends BasePg {

    public AccountPg(WebDriver driver) {
        super(driver);
    }

    // ParaBank Locators
    @FindBy(linkText = "Open New Account")
    WebElement openAccountMenu;

    @FindBy(id = "type")
    WebElement accountTypeDropdown;

    @FindBy(xpath = "//input[@value='Open New Account']")
    WebElement submitBtn;

    public void clickOpenAccountMenu() {
        waitAndClick(openAccountMenu);
    }

    public void createAccount(String accType) {
        wait.until(ExpectedConditions.visibilityOf(accountTypeDropdown));
        Select sel = new Select(accountTypeDropdown);
        sel.selectByVisibleText(accType); // SAVINGS or CHECKING

        // Wait for a second for the dynamic from-account dropdown to load (ParaBank specific behavior)
        try { Thread.sleep(1000); } catch (InterruptedException e) {}

        waitAndClick(submitBtn);
    }
}