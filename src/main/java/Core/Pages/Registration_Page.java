package Core.Pages;

import Core.DriverManager.GUIDriver;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class Registration_Page {
    private final GUIDriver driver;

    public Registration_Page(GUIDriver driver) {
        this.driver = driver;
    }

    //Locators
    By Gender_MR_Register_Form = By.id("id_gender1");
    By Gender_MRS_Register_Form = By.id("id_gender2");
    By Name_Register_Form = By.xpath("//input[@id='name']");
    By Email_Register_Form = By.xpath("//input[@id='email']");
    By Pass_Register_Form = By.xpath("//input[@name='password']");
    By Day_DropDownList_Register_Form = By.id("days");
    By Month_DropDownList_Register_Form = By.id("months");
    By Year_DropDownList_Register_Form = By.id("years");
    By FirstName_Register_Form = By.xpath("//input[@name='first_name']");
    By LastName_Register_Form = By.xpath("//input[@name='last_name']");
    By Company_Register_Form = By.xpath("//input[@data-qa='company']");
    By Address1_Register_Form = By.xpath("//input[@id='address1']");
    By Address2_Register_Form = By.xpath("//input[@id='address2']");
    By Country_Register_Form = By.cssSelector("[id=\"country\"]");
    By State_Register_Form = By.id("state");
    By City_Register_Form = By.id("city");
    By Zipcode_Register_Form = By.id("zipcode");
    By MobileNumber_Register_Form = By.id("mobile_number");
    By Button_CreateAccount_Register_Form = By.xpath("//button[@data-qa='create-account']");
    By Message_AccountCreated = By.xpath("//h2[@data-qa='account-created']");
    By Button_Continue = By.xpath("//a[@data-qa='continue-button']");
    //Actions

    

    @Step("Click on Gender MRS Radio Button")
    public Registration_Page ClickOnGenderMRSRadioButton() {
        driver.elementActions().Click(Gender_MRS_Register_Form);
        return this;
    }

    @Step("Click on Gender MR Radio Button")
    public Registration_Page ClickOnGenderMRRadioButton(String Gender) {
        driver.elementActions().Click(Gender_MR_Register_Form);
        return this;
    }

    @Step("Enter Name in Register Form")
    public Registration_Page EnterNameInRegisterForm(String Name) {
        driver.elementActions().SendKey(Name_Register_Form, Name);
        return this;
    }

    @Step("Enter Email in Register Form")
    public Registration_Page EnterEmailInRegisterForm(String Email) {
        driver.elementActions().SendKey(Email_Register_Form, Email);
        return this;
    }

    @Step("Enter Password in Register Form")
    public Registration_Page EnterPasswordInRegisterForm(String Password) {
        driver.elementActions().SendKey(Pass_Register_Form, Password);
        return this;
    }

    @Step("Select Day from DropDownList in Register Form")
    public Registration_Page SelectDayFromDropDownListInRegisterForm(String Day) {
        driver.elementActions().SelectFromDropDown(Day_DropDownList_Register_Form, Day);
        return this;
    }

    @Step("Select Month from DropDownList in Register Form")
    public Registration_Page SelectMonthFromDropDownListInRegisterForm(String Month) {
        driver.elementActions().SelectFromDropDown(Month_DropDownList_Register_Form, Month);
        return this;
    }

    @Step("Select Year from DropDownList in Register Form")
    public Registration_Page SelectYearFromDropDownListInRegisterForm(String Year) {
        driver.elementActions().SelectFromDropDown(Year_DropDownList_Register_Form, Year);
        return this;
    }

    @Step("Enter First Name in Register Form")
    public Registration_Page EnterFirstNameInRegisterForm(String FirstName) {
        driver.elementActions().SendKey(FirstName_Register_Form, FirstName);
        return this;
    }

    @Step("Enter Last Name in Register Form")
    public Registration_Page EnterLastNameInRegisterForm(String LastName) {
        driver.elementActions().SendKey(LastName_Register_Form, LastName);
        return this;
    }

    @Step("Enter Company in Register Form")
    public Registration_Page EnterCompanyInRegisterForm(String Company) {
        driver.elementActions().SendKey(Company_Register_Form, Company);
        return this;
    }

    @Step("Enter Address1 in Register Form")
    public Registration_Page EnterAddress1InRegisterForm(String Address1) {
        driver.elementActions().SendKey(Address1_Register_Form, Address1);
        return this;
    }

    @Step("Enter Address2 in Register Form")
    public Registration_Page EnterAddress2InRegisterForm(String Address2) {
        driver.elementActions().SendKey(Address2_Register_Form, Address2);
        return this;
    }

    @Step("Select Country from DropDownList in Register Form")
    public Registration_Page SelectCountryFromDropDownListInRegisterForm(String Country) {
        driver.elementActions().SelectFromDropDown(Country_Register_Form, Country);
        return this;
    }

    @Step("Enter State in Register Form")
    public Registration_Page EnterStateInRegisterForm(String State) {
        driver.elementActions().SendKey(State_Register_Form, State);
        return this;
    }

    @Step("Enter City in Register Form")
    public Registration_Page EnterCityInRegisterForm(String City) {
        driver.elementActions().SendKey(City_Register_Form, City);
        return this;
    }

    @Step("Enter Zipcode in Register Form")
    public Registration_Page EnterZipcodeInRegisterForm(String Zipcode) {
        driver.elementActions().SendKey(Zipcode_Register_Form, Zipcode);
        return this;
    }

    @Step("Enter Mobile Number in Register Form")
    public Registration_Page EnterMobileNumberInRegisterForm(String MobileNumber) {
        driver.elementActions().SendKey(MobileNumber_Register_Form, MobileNumber);
        return this;
    }

    @Step("Click on Create Account Button in Register Form")
    public Registration_Page ClickOnCreateAccountButtonInRegisterForm() {
        driver.elementActions().Click(Button_CreateAccount_Register_Form);
        return this;
    }

    @Step("Click on Continue Button in Register Form")
    public Home_Page ClickOnContinueButtonInRegisterForm() {
        driver.elementActions().Click(Button_Continue);
        return new Home_Page(driver);
    }


    //Validations

    @Step("Validate Account Created")
    public Registration_Page ValidateAccountCreated(String ExpectedAccountCreated) {
        String ActualAccountCreated = driver.elementActions().GetText(Message_AccountCreated);
        driver.hardAssert().assertTrue(ActualAccountCreated.equals(ExpectedAccountCreated), "Account not created");
        return this;
    }


}
