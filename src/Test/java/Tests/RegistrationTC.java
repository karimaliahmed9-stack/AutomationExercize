package Tests;

import ConfigureTest.BaseTest;
import Core.DataReaderManager.JsonReader;
import Core.DriverManager.GUIDriver;
import Core.Pages.Home_Page;
import Core.Pages.Registration_Page;
import io.qameta.allure.Description;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class RegistrationTC extends BaseTest {


//Tests
@Description("RegistrationWithValidData_TC_001: Verify that user can Register with valid credentials")
@Test
public void RegistrationWithValidData_TC_001() {

    new Registration_Page(driver)
            .ClickOnGenderMRRadioButton(jsonReader.getJsonData(""))
            .EnterPasswordInRegisterForm(jsonReader.getJsonData(""))
            .SelectDayFromDropDownListInRegisterForm(jsonReader.getJsonData(""))
            .SelectMonthFromDropDownListInRegisterForm(jsonReader.getJsonData(""))
            .SelectYearFromDropDownListInRegisterForm(jsonReader.getJsonData(""))
            .EnterFirstNameInRegisterForm(jsonReader.getJsonData(""))
            .EnterLastNameInRegisterForm(jsonReader.getJsonData(""))
            .EnterCompanyInRegisterForm(jsonReader.getJsonData(jsonReader.getJsonData("")))
            .EnterAddress1InRegisterForm(jsonReader.getJsonData(""))
            .EnterAddress2InRegisterForm(jsonReader.getJsonData(""))
            .SelectCountryFromDropDownListInRegisterForm(jsonReader.getJsonData(""))
            .EnterStateInRegisterForm(jsonReader.getJsonData(""))
            .EnterCityInRegisterForm(jsonReader.getJsonData(""))
            .EnterZipcodeInRegisterForm(jsonReader.getJsonData(""))
            .EnterMobileNumberInRegisterForm(jsonReader.getJsonData(""))
            .ClickOnCreateAccountButtonInRegisterForm()
            .ValidateAccountCreated(jsonReader.getJsonData(""));
}









    //Configurations

    @BeforeMethod
    public void Setup() {
        driver = new GUIDriver();
        new Home_Page(driver)
                .ClickOnSignup_Login_Button()
                .EnterEmailForLoginUser(jsonReader.getJsonData(""))
                .EnterPasswordForLoginUser(jsonReader.getJsonData(""))
                .ClickOnLoginButtonForLoginForm();

    }

    @AfterMethod
    public void TearDown() {
        driver.quitDriver();
    }

    @BeforeClass
    public void BeforeClass() {
        jsonReader = new JsonReader("RegistrationTC");
    }
}
