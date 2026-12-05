package Tests;

import ConfigureTest.BaseTest;
import Core.DataReaderManager.JsonReader;
import Core.DriverManager.GUIDriver;
import Core.Pages.Home_Page;
import Core.Pages.Signup_Login_Page;
import io.qameta.allure.Description;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Signup_LoginTC extends BaseTest {


    //Tests
    @Description("Signup_TC_001: Verify that user can signup with valid credentials")
    @Test
    public void Signup_TC_001() {
        new Home_Page(driver)
                .ClickOnSignup_Login_Button()
                .EnterNameForSignupUser(jsonReader.getJsonData(""))
                .EnterEmailForSignupUser(jsonReader.getJsonData(""));
        new Signup_Login_Page(driver)
                .ClickOnSignupButtonForSignupForm();
    }

    @Description("Signup_TC_002: Verify that user can Signup with Invalid Name ")
    @Test
    public void Signup_TC_002() {
        new Home_Page(driver)
                .ClickOnSignup_Login_Button()
                .EnterNameForSignupUser(jsonReader.getJsonData(""))
                .EnterEmailForSignupUser(jsonReader.getJsonData(""));
        new Signup_Login_Page(driver)
                .ClickOnSignupButtonForSignupForm();
    }

    @Description("Signup_TC_003: Verify that user can signup with Invalid Email ")
    @Test
    public void Signup_TC_003() {
        new Home_Page(driver)
                .ClickOnSignup_Login_Button()
                .EnterNameForSignupUser(jsonReader.getJsonData(""))
                .EnterEmailForSignupUser(jsonReader.getJsonData(""));
        new Signup_Login_Page(driver)
                .ClickOnSignupButtonForSignupForm();
        new Signup_Login_Page(driver)
                .ValidatePopupAppearWhenEmailSignupFieldLeaveEmpty();
    }

    @Description("Signup_TC_002: Verify that user can signup with Exists Email ")
    @Test
    public void Signup_TC_004() {
        new Home_Page(driver)
                .ClickOnSignup_Login_Button()
                .EnterNameForSignupUser(jsonReader.getJsonData(""))
                .EnterEmailForSignupUser(jsonReader.getJsonData(""));
        new Signup_Login_Page(driver)
                .ClickOnSignupButtonForSignupForm();
        new Signup_Login_Page(driver)
                .ValidateErrorMessageForSignupForm(jsonReader.getJsonData(""));
    }

    @Description("Signup_TC_002: Verify that user can signup with Empty Email Field ")
    @Test
    public void Signup_TC_005() {
        new Home_Page(driver)
                .ClickOnSignup_Login_Button()
                .EnterNameForSignupUser(jsonReader.getJsonData(""))
                .EnterEmailForSignupUser(jsonReader.getJsonData(""));
        new Signup_Login_Page(driver)
                .ClickOnSignupButtonForSignupForm();
        new Signup_Login_Page(driver)
                .ValidatePopupAppearWhenEmailSignupFieldLeaveEmpty();
    }

    @Description("Signup_TC_002: Verify that user can signup with Empty Name Field ")
    @Test
    public void Signup_TC_006() {
        new Home_Page(driver)
                .ClickOnSignup_Login_Button()
                .EnterNameForSignupUser(jsonReader.getJsonData(""))
                .EnterEmailForSignupUser(jsonReader.getJsonData(""));
        new Signup_Login_Page(driver)
                .ClickOnSignupButtonForSignupForm();
        new Signup_Login_Page(driver)
                .ValidatePopupAppearWhenNameSignupFieldLeaveEmpty();
    }

    @Description("Signup_TC_002: Verify that user can signup with Click on Button Signup And leave the Fields Empty ")
    @Test
    public void Signup_TC_007() {
        new Home_Page(driver)
                .ClickOnSignup_Login_Button()
                .EnterNameForSignupUser(jsonReader.getJsonData(""))
                .EnterEmailForSignupUser(jsonReader.getJsonData(""));
        new Signup_Login_Page(driver)
                .ClickOnSignupButtonForSignupForm();
        new Signup_Login_Page(driver)
                .ValidatePopupAppearWhenNameSignupFieldLeaveEmpty();
    }

    @Description("Login_TC_001: Verify that user can login with Valid Credentials ")
    @Test
    public void Login_TC_001() {
        new Home_Page(driver)
                .ClickOnSignup_Login_Button()
                .EnterEmailForLoginUser(jsonReader.getJsonData(""))
                .EnterPasswordForLoginUser(jsonReader.getJsonData(""))
                .ClickOnLoginButtonForLoginForm();
    }

    @Description("Login_TC_002: Verify that user can login with Invalid Email ")
    @Test
    public void Login_TC_002() {
        new Home_Page(driver)
                .ClickOnSignup_Login_Button()
                .EnterEmailForLoginUser(jsonReader.getJsonData(""))
                .EnterPasswordForLoginUser(jsonReader.getJsonData(""))
                .ClickOnLoginButtonForLoginForm()
                .ValidateErrorMessageForLoginForm(jsonReader.getJsonData(""));
    }

    @Description("Login_TC_003: Verify that user can login with Invalid Password ")
    @Test
    public void Login_TC_003() {
        new Home_Page(driver)
                .ClickOnSignup_Login_Button()
                .EnterEmailForLoginUser(jsonReader.getJsonData(""))
                .EnterPasswordForLoginUser(jsonReader.getJsonData(""))
                .ClickOnLoginButtonForLoginForm()
                .ValidateErrorMessageForLoginForm(jsonReader.getJsonData(""));
    }

    @Description("Login_TC_001: Verify that user can login with Click on Button Login And Leave Empty Email Field ")
    @Test
    public void Login_TC_004() {
        new Home_Page(driver)
                .ClickOnSignup_Login_Button()
                .EnterEmailForLoginUser(jsonReader.getJsonData(""))
                .EnterPasswordForLoginUser(jsonReader.getJsonData(""))
                .ClickOnLoginButtonForLoginForm()
                .ValidatePopupAppearWhenEmailLoginFieldLeaveEmpty();
    }

    @Description("Login_TC_001: Verify that user can login with Click on Button Login And Leave Empty Password Field ")
    @Test
    public void Login_TC_005() {
        new Home_Page(driver)
                .ClickOnSignup_Login_Button()
                .EnterEmailForLoginUser(jsonReader.getJsonData(""))
                .EnterPasswordForLoginUser(jsonReader.getJsonData(""))
                .ClickOnLoginButtonForLoginForm()
                .ValidatePopupAppearWhenPassFieldLeaveEmpty();
    }

    @Description("Login_TC_001: Verify that user can login with Click on Button Login And Leave Empty Fields ")
    @Test
    public void Login_TC_006() {
        new Home_Page(driver)
                .ClickOnSignup_Login_Button()
                .EnterEmailForLoginUser(jsonReader.getJsonData(""))
                .EnterPasswordForLoginUser(jsonReader.getJsonData(""))
                .ClickOnLoginButtonForLoginForm()
                .ValidatePopupAppearWhenEmailLoginFieldLeaveEmpty();
    }


//Configurations

    @BeforeMethod
    public void Setup() {
        driver = new GUIDriver();
    }

    @AfterMethod
    public void TearDown() {
        driver.quitDriver();
    }

    @BeforeClass
    public void BeforeClass() {
        jsonReader = new JsonReader("DataForSignup_LoginTc");
    }


}
