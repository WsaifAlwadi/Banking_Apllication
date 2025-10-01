package pages;

import org.openqa.selenium.By;
import utilities.Driver;

public class HomePage {


    public By customerLogInBtn = By.xpath("//button[@ng-click='customer()']");
    public By bankManagerLogInBtn = By.xpath("//button[@ng-click='manager()']");

    public CustomerLoginPage clickCustomerLogin() {
        Driver.getDriver().findElement(customerLogInBtn).click();
        return new CustomerLoginPage();
    }

    public ManagerPage clickManagerLogIn() {
        Driver.getDriver().findElement(bankManagerLogInBtn).click();
        return new ManagerPage();
    }
}