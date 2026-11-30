package Core.Pages;

import Core.DriverManager.GUIDriver;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.testng.annotations.Test;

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
    By ContactUS  = By.linkText(" Contact us");
    By Button_DeleteAccount = By.linkText(" Delete Account");
    By Button_Logout = By.linkText(" Logout");
    By Button_AddToCart_ForAllProduct = By.xpath("//a [@data-product-id]");
    By Lable_Subscription_BottomTheHomePage = By.xpath("//h2[normalize-space()='Subscription']");

    //Action on Locator

    @Step("Click on Home Button")
    public Home_Page ClickOnHomeButton(){
        driver.elementActions().Click(Home);
        return this;
    }
    @Step("Scroll to The Bottom Of the Home Page ")
    public Home_Page ScrollToTheBottomOfTheHomePage(){

        return this;
    }



    //Validations



}
