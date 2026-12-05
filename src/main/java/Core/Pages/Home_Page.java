package Core.Pages;

import Core.DriverManager.GUIDriver;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class Home_Page {
    private final GUIDriver driver;

    public Home_Page(GUIDriver driver) {
        this.driver = driver;
    }

    //Locator
    By Home = By.linkText(" Home");
    By Products = By.linkText(" Products");
    By Cart = By.linkText(" Cart");
    By Signup_Login = By.linkText(" Signup / Login");
    By ContactUS = By.linkText(" Contact us");
    By Api = By.linkText(" API Testing");
    By TC = By.linkText(" Test Cases");
    By Button_DeleteAccount = By.linkText(" Delete Account");
    By Button_Logout = By.linkText(" Logout");
    By Lable_Subscription_BottomTheHomePage = By.xpath("//h2[normalize-space()='Subscription']");

    By UserLoggedIn = By.xpath("//a[contains(.,'Logged in as')]/b");


    By Lable_DeletedAccount = By.xpath("//b[normalize-space()='Account Deleted!']");
    By Button_Continue = By.xpath("//a[@data-qa='continue-button']");


    //ActionS


    @Step("Click on Button Signup-login")
    public Signup_Login_Page ClickOnSignup_Login_Button() {
        driver.elementActions().Click(Signup_Login);
        return new Signup_Login_Page(driver);
    }

    @Step("Click on Button Logout")
    public Signup_Login_Page ClickOnLogoutButton() {
        driver.elementActions().Click(Button_Logout);

        return new Signup_Login_Page(driver);
    }

    @Step("Click on Button Delete Account")
    public Home_Page ClickOnDeleteAccountButton() {
        driver.elementActions().Click(Button_DeleteAccount);

        return this;
    }

    @Step("Click on Button ContactUs")
    public ContactUs_Page ClickOnContactUsButton() {
        driver.elementActions().Click(ContactUS);

        return new ContactUs_Page(driver);
    }

    @Step("Click on Button Cart ")
    public Cart_Page ClickOnCartButton() {
        driver.elementActions().Click(Cart);

        return new Cart_Page(driver);
    }

    @Step("Click on Button Products ")
    public Product_Page ClickOnProductsButton() {
        driver.elementActions().Click(Products);

        return new Product_Page(driver);
    }

    @Step("Click on Button Api ")
    public API_Page ClickOnApiButton() {
        driver.elementActions().Click(Api);

        return new API_Page(driver);
    }

    @Step("Click on Button Test Cases ")
    public Test_Case_Page ClickOnTestCasesButton() {
        driver.elementActions().Click(TC);

        return new Test_Case_Page(driver);
    }

    @Step("Click on Button Continue ")
    public Home_Page ClickOnContinueButton() {
        driver.elementActions().Click(Button_Continue);
        return this;
    }


    //Validations


    @Step("Validate Logged in User")
    public Home_Page ValidateLoggedInUser(String username) {
        String ActualLoggedInUser = driver.elementActions().GetText(UserLoggedIn);
        driver.hardAssert().assertTrue(ActualLoggedInUser.equals(username), "User Not Matched  !!!");
        return this;
    }

    @Step("Validate Deleted Account")
    public Home_Page ValidateDeletedAccount(String ExpectedDeletedAccount) {
        String ActualDeletedAccount = driver.elementActions().GetText(Lable_DeletedAccount);
        driver.hardAssert().assertTrue(ActualDeletedAccount.equals(ExpectedDeletedAccount), "Deleted Account Invalid !!!");
        return this;
    }

    @Step("Validate Subscription Label at Bottom of Home Page")
    public Home_Page ValidateSubscriptionLabelAtBottomOfHomePage(String Expected) {
        String Actual = driver.elementActions().GetText(Lable_Subscription_BottomTheHomePage);
        driver.hardAssert().assertEquals(Actual, Expected, "Subscription Label is not displayed at the bottom of the Home Page!!!");
        return this;
    }


}
