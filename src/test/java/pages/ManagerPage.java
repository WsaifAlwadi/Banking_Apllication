package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import utilities.Driver;

import java.util.List;

public class ManagerPage {

    //main BTN
    public By addCustomerBtn = By.xpath("//button[@ng-click='addCust()']");
    public By openAccBtn = By.xpath("//button[@ng-click='openAccount()']");
    public By showCostumersBtn = By.xpath("//button[@ng-click='showCust()']");
    public By homeBtn = By.xpath("//button[@ng-click='home()']");

    //form items
    public By fnameInput = By.xpath("//input[@ng-model='fName']");
    public By lnameInput = By.xpath(" //input[@ng-model='lName']");
    public By pcInput = By.xpath("//input[@ng-model='postCd']");
    public By submitBtn = By.xpath("//button[@type='submit']");

    public By deleteCustomerBtn = By.xpath("//tbody//tr//button");
    public ManagerPage clickDeleteCustomer() {
        List<WebElement> deleteButtons = Driver.getDriver().findElements(deleteCustomerBtn);
        while (!deleteButtons.isEmpty()) {
            deleteButtons.get(0).click();
            deleteButtons = Driver.getDriver().findElements(deleteCustomerBtn);
        }
        return this;
    }

    public ManagerPage enterFname(String Fname){
        Driver.getDriver().findElement(fnameInput).sendKeys(Fname);
        return this;
    }

    public ManagerPage enterLname(String Lname){
        Driver.getDriver().findElement(lnameInput).sendKeys(Lname);
        return this;
    }

    public ManagerPage enterPc(String pc){
        Driver.getDriver().findElement(pcInput).sendKeys(pc);
        return this;
    }

    public ManagerPage clickSubmit(){
        Driver.getDriver().findElement(submitBtn).click();
        return this;
    }

    public ManagerPage clickAddCustomer() {
        Driver.getDriver().findElement(addCustomerBtn).click();
        return this;
    }

    public ManagerPage clickOpenAcc() {
        Driver.getDriver().findElement(openAccBtn).click();
        return this;
    }

    public ManagerPage clickCostumers() {
        Driver.getDriver().findElement(showCostumersBtn).click();
        return this;
    }

    public HomePage clickHomeBtn(){
        Driver.getDriver().findElement(homeBtn).click();
        return new HomePage();
    }

}
