package Core.Pages;

import Core.DriverManager.GUIDriver;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class ContactUs_Page {
    private final GUIDriver driver;
    public ContactUs_Page(GUIDriver driver) {
        this.driver = driver;
    }

    //Locators

    By Name = By.cssSelector("[name=\"name\"]");
    By Email = By.cssSelector("[name=\"email\"]");
    By Subject = By.cssSelector("[name=\"subject\"]");
    By Message = By.cssSelector("[id=\"message\"]");
    By Button_ChooseFile = By.xpath("//input[@name=\"upload_file\"]");
    By Button_Submit  = By.cssSelector("[name=\"submit\"]");

    //Actions

    @Step("Enter Name : {0}")
    public ContactUs_Page EnterName(String name){
        return this;
    }
    @Step("Enter Email : {0}")
    public ContactUs_Page EnterEmail(String email){
        return this;
    }

    @Step("Enter Subject : {0}")
    public ContactUs_Page EnterSubject(String subject){
        return this;
    }
    @Step("Enter Message : {0}")
    public ContactUs_Page EnterMessage(String message){
        return this;
    }
    @Step("Click on Choose File Button")
    public ContactUs_Page ClickOnChooseFileButton(){
        return this;
    }
    @Step("Click on Submit Button")
    public ContactUs_Page ClickOnSubmitButton(){
        return this;
    }

    //Validations

}
