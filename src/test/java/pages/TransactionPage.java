package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import utilities.Driver;

public class TransactionPage {

    By depositBtn = By.xpath("//button[@ng-click='deposit()']");
    By withdrawlBtn = By.xpath("//button[@ng-click='withdrawl()']");
    By submitBtn = By.xpath("//button[@type='submit']");
    By amountInput = By.xpath("//input[@ng-model='amount']");
    By logoutBtn = By.xpath("//button[@ng-show='logout']");
    By msg = By.xpath("//span[@ng-show='message']");
    By balanceLocator = By.xpath("//div[contains(@class,'center')]/strong[2]");

    public TransactionPage clickDeposited(){
        Driver.getDriver().findElement(depositBtn).click();
        return this;
    }

    public TransactionPage enterAmount(String amount){
        Driver.getDriver().findElement(amountInput).clear();
        Driver.getDriver().findElement(amountInput).sendKeys(amount);
        return this;
    }

    public TransactionPage clickSubmit(){
        Driver.getDriver().findElement(submitBtn).click();
        return this;
    }

    public TransactionPage clickLogout(){
        Driver.getDriver().findElement(logoutBtn).click();
        return this;
    }

    public TransactionPage clickWithdrawn(){
        Driver.getDriver().findElement(withdrawlBtn).click();
        return this;
    }

    //Verify deposit transactions
    public  TransactionPage assertSuccessful(){
        String actualMsg = Driver.getDriver().findElement(msg).getText();
        Assert.assertTrue(actualMsg.toLowerCase().contains("successful"),
                "Expected success message, but got: " + actualMsg);
        return this;
    }
}
