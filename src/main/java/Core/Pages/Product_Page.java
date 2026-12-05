package Core.Pages;

import Core.DriverManager.GUIDriver;
import io.qameta.allure.Step;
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
    By Lable_AllProduct = By.xpath("//h2[normalize-space()='All Products']");

    //Actions

    @Step("Click on Button Continue Shopping")
    public Product_Page ClickOnContinueShoppingButton() {
        driver.elementActions().Click(Button_Continue_Shopping);
        return this;
    }
    @Step("Click on Button View Cart")
    public Cart_Page ClickOnViewCartButton() {
        driver.elementActions().Click(Button_ViewCart);
        return new Cart_Page(driver);
    }
    @Step("Enter Product Name in Search Field")
    public Product_Page EnterProductNameInSearchField(String ProductName) {
        driver.elementActions().SendKey(Search_Field, ProductName);
        return this;
    }
    @Step("Click on Button Search")
    public Product_Page ClickOnSearchButton() {
        driver.elementActions().Click(Button_Search);
        return this;
    }

    //Validations

    @Step("Validate All Products Label")
    public Product_Page ValidateAllProductsLabel(String Expected) {
        String Actul = driver.elementActions().GetText(Lable_AllProduct);
        driver.hardAssert().assertEquals(Actul, Expected, "All Products Label is not displayed!!!");
        return this;
    }

}
