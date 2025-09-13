package com.miusuario.ejercicio1;
import org.openqa.selenium.By;

public class HomePageLocators {

    public static final By DROPDOWN_TABLETS = By.cssSelector("a[href*='route=product/category'][href*='path=57']");
    public static final By DROPDOWN_PHONES = By.cssSelector("a.list-group-item[href='http://opencart.abstracta.us:80/index.php?route=product/category&path=24']:not(.active)");
    public static final By ADD_FIRST_PRODUCT_BUTTON = By.cssSelector("button[onclick=\"cart.add('49', '1');\"]");
    public static final By ADD_SECOND_PRODUCT_BUTTON = By.xpath("//button[@type='button' and @onclick=\"cart.add('28', '1');\"]");
    public static final By CART_BUTTON = By.cssSelector("button[data-toggle='dropdown'][class*='btn-inverse'][class*='dropdown-toggle']");

}
