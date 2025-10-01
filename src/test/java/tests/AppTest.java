package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.CustomerLoginPage;
import pages.HomePage;
import utilities.ConfigReader;
import utilities.Driver;
/*HomeWork For Weekend :2Example 2: Banking Application Test
Target: https://www.globalsqa.com/angularJs-protractor/BankingProject/#/login
Test Scenario:
Open 5 new customer accounts
Deposit 100 USD to each account
Withdraw 100 USD from any one account
Delete all created accounts
Verify account operations
Page Objects Needed:
ManagerLoginPage (manager interface elements)
CustomerManagementPage (add/delete customer elements)
AccountManagementPage (account creation elements)
CustomerLoginPage (customer interface elements)
TransactionPage (deposit/withdraw elements)
Assertions:
Verify account creation success
Verify deposit transactions
Verify withdrawal transactions
Verify account balance updates
Verify account deletion*/

public class AppTest {


    @DataProvider(name = "newAccData")
    public Object[][] getNewAccData() {
        return new Object[][]{
                {"John", "Doe", "E89898"},
                {"Mia", "Rie", "E89898"},
                {"Simon", "Lee", "E89898"},
                {"Nina", "Doe", "E89898"},
                {"Jane", "Smith", "E89898"}
        };
    }


    //. Open 5 new customer accounts
    @Test(dataProvider = "newAccData", priority = -1)
    public void openNewAcc(String fname, String lname, String pcode) {
        Driver.getDriver().get(ConfigReader.getProperty("bank_url"));
        HomePage homePage = new HomePage();

        homePage.clickManagerLogIn()
                .clickAddCustomer()
                .enterFname(fname)
                .enterLname(lname)
                .enterPc(pcode)
                .clickSubmit();

        //Verify account creation success
        String alertText = Driver.getDriver().switchTo().alert().getText();
        Assert.assertTrue(alertText.contains("successfully"));
        Driver.getDriver().switchTo().alert().accept();

    }

    @Test ()
    public void TransactionOp() {
        Driver.getDriver().get(ConfigReader.getProperty("bank_url"));
        CustomerLoginPage customerLoginPage = new CustomerLoginPage();
        HomePage homePage = new HomePage();

        homePage.clickCustomerLogin();

        // . Deposit 100 USD to each account
        int totalUsers = customerLoginPage.getUsersCount();

        for (int i = 1; i < totalUsers; i++) {

            customerLoginPage.selectUserByIndex(i)
                    .clickLogin()
                    .clickDeposited()
                    .enterAmount("100")
                    .clickSubmit()
                    .assertSuccessful()
                    .clickLogout();

            Driver.getWait().until(ExpectedConditions
                    .visibilityOfElementLocated(By.id("userSelect")));


            // Re-initialize CustomerLoginPage after logout to avoid stale element issues
            customerLoginPage = new CustomerLoginPage();

        }
        //. Withdraw 100 USD from any one account
        customerLoginPage.selectUserByIndex(1)
                .clickLogin()
                .clickWithdrawn()
                .enterAmount("100")
                .clickSubmit()
                .clickLogout();
    }

    @Test
    void deleteAllAccounts(){
        Driver.getDriver().get(ConfigReader.getProperty("bank_url"));
        HomePage homePage = new HomePage();
        homePage.
                clickManagerLogIn()
                .clickCostumers()
                .clickDeleteCustomer();
    }


    @AfterClass
    void close(){
        Driver.closeDriver();
    }

}

// Re-initialize the CustomerLoginPage object after logout.
// Reason: After logout, the page reloads and the old elements stored
// in the previous CustomerLoginPage object become stale (StaleElementReferenceException).
// Creating a new object ensures that we interact with the fresh DOM elements
// on the current page, allowing further operations like selecting a user or login.
//customerLoginPage = new CustomerLoginPage();