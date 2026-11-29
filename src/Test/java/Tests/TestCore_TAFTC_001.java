package Tests;

import ConfigureTest.BaseTest;
import Core.DriverManager.GUIDriver;
import Core.Pages.Home_Page;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TestCore_TAFTC_001 extends BaseTest {


    //Test
    @Test
    public void TestCore_TAF() {

    }


    //Configurations

    @BeforeMethod
    public void Setup() {
        driver = new GUIDriver();
        new Home_Page(driver);

    }

    @AfterMethod
    public void TearDown() {
        driver.quitDriver();
    }
}
