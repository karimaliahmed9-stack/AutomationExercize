package Tests;

import ConfigureTest.BaseTest;
import Core.DataReaderManager.JsonReader;
import Core.DriverManager.GUIDriver;
import Core.Pages.Home_Page;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Signup_LoginTC extends BaseTest {


    //Tests
    @Test
    public void Signup_Login_TC_001() {
        new Home_Page(driver)
                .ClickOnSignup_Login_Button();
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
