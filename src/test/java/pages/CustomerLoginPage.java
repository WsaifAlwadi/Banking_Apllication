package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.Select;
import utilities.Driver;

public class CustomerLoginPage {

    //    . Deposit 100 USD to each account
    By nameSelect = By.id("userSelect");
    By loginBtn = By.xpath("//button[@type='submit']");

    public int getUsersCount(){
        Select sel = new Select(Driver.getDriver().findElement(nameSelect));
        return sel.getOptions().size();
    }

    public CustomerLoginPage selectUserByIndex(int index){
        new Select(Driver.getDriver().findElement(nameSelect)).selectByIndex(index);
        return this;
    }

    public TransactionPage clickLogin(){
        Driver.getDriver().findElement(loginBtn).click();
        return new TransactionPage();
    }


}
