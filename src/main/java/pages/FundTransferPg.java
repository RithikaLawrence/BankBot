package pages;

import base.BasePg;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class FundTransferPg extends BasePg {

    public FundTransferPg(WebDriver driver) {
        super(driver);
    }

    // ParaBank Locators
    @FindBy(linkText = "Transfer Funds")
    WebElement transferMenu;

    @FindBy(id = "amount")
    WebElement amountInput;

    @FindBy(xpath = "//input[@value='Transfer']")
    WebElement transferBtn;

    public void clickTransferMenu() {
        waitAndClick(transferMenu);
    }

    public void transferFunds(String amount) {
        // Wait a bit for the dynamic account dropdowns to load data
        try { Thread.sleep(1000); } catch (InterruptedException e) {}

        waitAndSendKeys(amountInput, amount);
        waitAndClick(transferBtn);
    }
}