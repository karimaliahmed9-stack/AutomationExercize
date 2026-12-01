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
    By Button_AddToCart_ForAllProduct = By.xpath("//a [@data-product-id]");
    By Lable_Subscription_BottomTheHomePage = By.xpath("//h2[normalize-space()='Subscription']");

    //Action on Locator

    @Step("Click on Button Signup-login")
    public Signup_Login_Page ClickOnSignup_Login_Button() {
        driver.elementActions().Click(Signup_Login);
        /// /TODO
        return new Signup_Login_Page(driver);
    }

    @Step("Click on Button Logout")
    public Home_Page ClickOnLogoutButton() {
        /// /TODO

        return this;
    }

    @Step("Click on Button Delete Account")
    public Home_Page ClickOnDeleteAccountButton() {
        /// /TODO

        return this;
    }

    @Step("Click on Button ContactUs")
    public ContactUs_Page ClickOnContactUsButton() {
        /// /TODO

        return new ContactUs_Page(driver);
    }

    @Step("Click on Button Cart ")
    public Cart_Page ClickOnCartButton() {
        /// /TODO

        return new Cart_Page(driver);
    }

    @Step("Click on Button Products ")
    public Product_Page ClickOnProductsButton() {
        /// /TODO

        return new Product_Page(driver);
    }

    @Step("Click on Button Api ")
    public API_Page ClickOnApiButton() {
        /// /TODO

        return new API_Page(driver);
    }

    @Step("Click on Button Test Cases ")
    public Test_Case_Page ClickOnTestCasesButton() {
        /// /TODO

        return new Test_Case_Page(driver);
    }

    //Validations


}
