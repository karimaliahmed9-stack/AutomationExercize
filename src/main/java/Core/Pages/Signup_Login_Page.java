package Core.Pages;

import Core.DriverManager.GUIDriver;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class Signup_Login_Page {
    private final GUIDriver driver;
    public Signup_Login_Page(GUIDriver driver) {
        this.driver = driver;
    }


    //Locators

    By Name_For_Signup_Form = By.xpath("//input[@name='name']");
    By Email_For_Signup_Form = By.xpath("//input[@data-qa='signup-email']");
    By Button_For_Signup_Form = By.xpath("//button[@data-qa='signup-button']");
    By Email_For_Login_Form = By.xpath("//input[@data-qa='login-email']");
    By Pass_For_Login_Form = By.xpath("//input[@data-qa='login-password']");
    By Button_For_Login_Form = By.xpath("//button[@data-qa='login-button']");


    By Error_Message_Login_Form = By.xpath("//p[normalize-space()='Your email or password is incorrect!']");
    By Error_Message_Signup_Form = By.xpath("//p[normalize-space()='Email Address already exist!']");

    By Message_AccountCreated = By.xpath("//h2[@data-qa='account-created']");
    By Button_Continue = By.xpath("//a[@data-qa='continue-button']");






    //Actions

    @Step("Click on Signup Button")
    public Signup_Login_Page ClickOnSignupButton(){
        return this;
    }

    @Step("Enter Name For Signup User ")
    public Signup_Login_Page EnterNameForSignupUser(String Name){

        return this;
    }
    @Step("Enter Email For Signup User ")
    public Signup_Login_Page EnterEmailForSignupUser(String Email){
        return this;
    }
    @Step("Click on Signup Button")
    public Signup_Login_Page ClickOnSignupButtonForSignupForm(){
        return this;
    }

    @Step("Enter Email For Login User ")
    public Signup_Login_Page EnterEmailForLoginUser(String Email){
        return this;
    }
    @Step("Enter Password For Login User ")
    public Signup_Login_Page EnterPasswordForLoginUser(String Password){
        return this;
    }
    @Step("Click on Login Button")
    public Signup_Login_Page ClickOnLoginButtonForLoginForm(){
        return this;
    }



    //Validations

}
