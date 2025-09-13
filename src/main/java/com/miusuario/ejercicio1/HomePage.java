package com.miusuario.ejercicio1;

import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;

public class HomePage extends PageObject {

    public void clickOnTabletsDropdown() {
        $(HomePageLocators.DROPDOWN_TABLETS).click();
    }

    public void clickOnAddFirstProduct() {
        $(HomePageLocators.ADD_FIRST_PRODUCT_BUTTON).click();
    }

    public void clickOnLaptopsDropdown() {
        $(HomePageLocators.DROPDOWN_PHONES).click();
    }

    public void clickOnAddSecondProduct() {
        $(HomePageLocators.ADD_SECOND_PRODUCT_BUTTON).click();
    }

    public void openCart() {
        $(HomePageLocators.CART_BUTTON).click();
    }

    public void assertDropdownVisible(By locator) {
        com.miusuario.ejercicio1.utils.AssertionsUtils.assertElementIsVisible($(locator));
    }
}

