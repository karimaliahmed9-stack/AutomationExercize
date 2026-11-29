package Core.Pages;

import Core.DriverManager.GUIDriver;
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
    By ContactUS  = By.linkText(" Contact us");
    By Name_For_Signup_Form = By.xpath("//input[@name='name']");
    By Email_For_Signup_Form = By.xpath("//input[@data-qa='signup-email']");
    By Button_For_Signup_Form = By.xpath("//button[@data-qa='signup-button']");
    By Email_For_Login_Form = By.xpath("//input[@data-qa='login-email']");
    By Pass_For_Login_Form = By.xpath("//input[@data-qa='login-password']");
    By Button_For_Login_Form = By.xpath("//button[@data-qa='login-button']");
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
    By Button_DeleteAccount = By.linkText(" Delete Account");
    By Button_Logout = By.linkText(" Logout");
    By Error_Message_Login_Form = By.xpath("//p[normalize-space()='Your email or password is incorrect!']");
    By Error_Message_Signup_Form = By.xpath("//p[normalize-space()='Email Address already exist!']");
    By Search_Field = By.id("search_product");
    By Button_Search = By.xpath("//button[@id='submit_search']");
    By Button_AddToCart_ForAllProduct = By.xpath("//a [@data-product-id]");
    By Button_Continue_Shopping = By.xpath("//button[@data-dismiss=\"modal\"]");
    By Button_ViewCart = By.linkText("View Cart");
    By Button_ProceedToCheckout = By.xpath("//a[normalize-space()='Proceed To Checkout']");
    By Lable_ShoppingCart = By.className("active");
    By Lable_Subscription_BottomTheHomePage = By.xpath("//h2[normalize-space()='Subscription']");
    By Lable_TC_tcpage = By.xpath("////b[normalize-space()='Test Cases']");
    By Lable_API_apipage = By.xpath("//b[normalize-space()='APIs List for practice']");















    //Action on Locator



    //Validations



}
