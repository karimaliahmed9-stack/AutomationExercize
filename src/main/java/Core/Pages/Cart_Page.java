package Core.Pages;

import Core.DriverManager.GUIDriver;
import org.openqa.selenium.By;

public class Cart_Page {
    private final GUIDriver driver;
    public Cart_Page(GUIDriver driver) {
        this.driver = driver;
    }
    //Locators



    By Button_ProceedToCheckout = By.xpath("//a[normalize-space()='Proceed To Checkout']");
    By Lable_ShoppingCart = By.className("active");
    By Button_AddToCart_ForAllProduct = By.xpath("//a [@data-product-id]");


    //Actions

    //Validations

}
