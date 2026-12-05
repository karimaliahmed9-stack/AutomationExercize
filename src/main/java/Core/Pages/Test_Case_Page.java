package Core.Pages;


import Core.DriverManager.GUIDriver;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class Test_Case_Page {
    private final GUIDriver driver;

    public Test_Case_Page(GUIDriver driver) {
        this.driver = driver;
    }


    //Locators

    By Lable_TC_tcpage = By.xpath("//b[normalize-space()='Test Cases']");

    //Actions

    //Validations
    @Step("Validate Test Cases Page is Displayed")
    public Test_Case_Page ValidateTestCasesPageIsDisplayed(String Expected) {
        String Actul = driver.elementActions().GetText(Lable_TC_tcpage);
        driver.hardAssert().assertEquals(Actul, Expected, "Test Cases Page is not Displayed!!!");
        return this;
    }


}