package Core.Pages;

import Core.DriverManager.GUIDriver;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class API_Page {
    private final GUIDriver driver;
    public API_Page(GUIDriver driver) {
        this.driver = driver;
    }

    //Locators

    By Lable_API_apipage = By.xpath("//b[normalize-space()='APIs List for practice']");

    //Actions


    //Validations
    @Step("Validate that the user is on the API page")
    public API_Page ValidateThatTheUserIsOnTheAPIPage()
    {
        return this;
    }


}
