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


    //Actions


    @Step("Enter Name For Signup User ")
    public Signup_Login_Page EnterNameForSignupUser(String Name) {
        driver.elementActions().SendKey(Name_For_Signup_Form, Name);
        return this;
    }

    @Step("Enter Email For Signup User ")
    public Registration_Page EnterEmailForSignupUser(String Email) {
        driver.elementActions().SendKey(Email_For_Signup_Form, Email);
        return new Registration_Page(driver);
    }

    @Step("Click on Signup Button")
    public Registration_Page ClickOnSignupButtonForSignupForm() {
        driver.elementActions().Click(Button_For_Signup_Form);
        return new Registration_Page(driver);
    }

    @Step("Enter Email For Login User ")
    public Signup_Login_Page EnterEmailForLoginUser(String Email) {
        driver.elementActions().SendKey(Email_For_Login_Form, Email);
        return this;
    }

    @Step("Enter Password For Login User ")
    public Signup_Login_Page EnterPasswordForLoginUser(String Password) {
        driver.elementActions().SendKey(Pass_For_Login_Form, Password);
        return this;
    }

    @Step("Click on Login Button")
    public Signup_Login_Page ClickOnLoginButtonForLoginForm() {
        driver.elementActions().Click(Button_For_Login_Form);
        return this;
    }


    //Validations


    @Step("Validate Error Message For Login Form")
    public Signup_Login_Page ValidateErrorMessageForLoginForm(String ExpectedErrorMessage) {
        String ActualErrorMessage = driver.elementActions().GetText(Error_Message_Login_Form);
        driver.hardAssert().assertEquals(ActualErrorMessage, ExpectedErrorMessage, "Error Message For Login is Invalid");
        return this;
    }

    @Step("Validate Error Message For Signup Form")
    public Signup_Login_Page ValidateErrorMessageForSignupForm(String ExpectedErrorMessage) {
        String ActualErrorMessage = driver.elementActions().GetText(Error_Message_Signup_Form);
        driver.hardAssert().assertEquals(ActualErrorMessage, ExpectedErrorMessage, "Error Message For Signup is Invalid");
        return this;
    }

    @Step("Validate Popup Appear when Email Field leave Empty For Login ")
    public Signup_Login_Page ValidatePopupAppearWhenEmailLoginFieldLeaveEmpty() {
        String ActualPopupMessage = driver.elementActions().GetValidationMessage(Email_For_Signup_Form);
        driver.hardAssert().assertFalse(ActualPopupMessage != null && !ActualPopupMessage.isEmpty(), "Browser validation message was not triggered! ");
        return this;
    }

    @Step("Validate Popup Appear when Password Field leave Empty For Login ")
    public Signup_Login_Page ValidatePopupAppearWhenPassFieldLeaveEmpty() {
        String ActualPopupMessage = driver.elementActions().GetValidationMessage(Pass_For_Login_Form);
        driver.hardAssert().assertFalse(ActualPopupMessage != null && !ActualPopupMessage.isEmpty(), "Browser validation message was not triggered! ");
        return this;
    }

    @Step("Validate Popup Appear when Email Field leave Empty For Signup ")
    public Signup_Login_Page ValidatePopupAppearWhenEmailSignupFieldLeaveEmpty() {
        String ActualPopupMessage = driver.elementActions().GetValidationMessage(Email_For_Signup_Form);
        driver.hardAssert().assertFalse(ActualPopupMessage != null && !ActualPopupMessage.isEmpty(), "Browser validation message was not triggered! ");
        return this;
    }

    @Step("Validate Popup Appear when Name Field leave Empty For Signup  ")
    public Signup_Login_Page ValidatePopupAppearWhenNameSignupFieldLeaveEmpty() {
        String ActualPopupMessage = driver.elementActions().GetValidationMessage(Name_For_Signup_Form);
        driver.hardAssert().assertFalse(ActualPopupMessage != null && !ActualPopupMessage.isEmpty(), "Browser validation message was not triggered! ");
        return this;
    }

}
