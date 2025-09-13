package com.miusuario.ejercicio1;

import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.support.ui.Select;
import static com.miusuario.ejercicio1.CheckoutPageLocators.*;

public class CheckoutPage extends PageObject {

    public void goToCheckout() {
        $(GOTOCHECKOUT).click();
    }

    public void selectGuestCheckout() {
        $(GUEST_USER_CHECKBOX).click();
        $(CONTINUE_CHECKOUT).click();
    }

    public void fillBillingDetails() {
        $(FIRST_NAME).sendKeys("Gabi");
        $(LAST_NAME).sendKeys("Borrero");
        $(EMAIL).sendKeys("gabi.borrero@email.com");
        $(PHONE).sendKeys("097320649");
        $(ADDRESS).sendKeys("26 de marzo 3364");
        $(CITY).sendKeys("Montevideo");
        $(ZIP_CODE).sendKeys("11300");

        Select countryDropdown = new Select($(COUNTRY));
        countryDropdown.selectByVisibleText("Uruguay");

        Select regionDropdown = new Select($(REGION));
        regionDropdown.selectByVisibleText("Montevideo");

        $(CONTINUE_BUTTON).click();
    }

    public void continueShippingMethod() {
        $(CONTINUE_SHIPPING_BUTTON).click();
    }

    public void agreeToTerms() {
        $(TERM_COND_AGREE).click();
    }

    public void continuePaymentMethod() {
        $(CONTINUE_PAYMENT_BUTTON).click();
    }

    public void confirmOrder() {
        $(CONFIRM_ORDER).click();
    }

    public boolean isOrderPlaced() {
        return $(PLACE_ORDER_MESSAGE).isDisplayed();
    }
}
