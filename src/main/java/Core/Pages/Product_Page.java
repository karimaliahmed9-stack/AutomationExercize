package Core.Pages;

import Core.DriverManager.GUIDriver;
import org.openqa.selenium.By;

public class Product_Page {
    private final GUIDriver driver;

    public Product_Page(GUIDriver driver) {
        this.driver = driver;
    }

    //Locators

    By Button_Continue_Shopping = By.xpath("//button[@data-dismiss=\"modal\"]");
    By Button_ViewCart = By.linkText("View Cart");
    By Search_Field = By.id("search_product");
    By Button_Search = By.xpath("//button[@id='submit_search']");


    //Actions

    //Validations

}
