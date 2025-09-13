package com.miusuario.ejercicio1;

import org.openqa.selenium.By;

public class CheckoutPageLocators {

    public static final By GOTOCHECKOUT = By.cssSelector("a[href*='route=checkout/checkout'] strong");
    public static final By GUEST_USER_CHECKBOX = By.cssSelector("input[type='radio'][name='account'][value='guest']");
    public static final By CONTINUE_CHECKOUT = By.xpath("//input[@id='button-account']");
    public static final By CONTINUE_BUTTON = By.id("button-guest");
    public static final By CONTINUE_SHIPPING_BUTTON = By.id("button-shipping-method");
    public static final By TERM_COND_AGREE = By.xpath("//input[@name='agree']");
    public static final By CONTINUE_PAYMENT_BUTTON = By.id("button-payment-method");
    public static final By CONFIRM_ORDER = By.id("button-confirm");
    public static final By PLACE_ORDER_MESSAGE = By.xpath("//h1[text()='Your order has been placed!']");

    // Billing Fields
    public static final By FIRST_NAME = By.cssSelector("#input-payment-firstname");
    public static final By LAST_NAME = By.cssSelector("#input-payment-lastname");
    public static final By EMAIL = By.cssSelector("#input-payment-email");
    public static final By PHONE = By.cssSelector("#input-payment-telephone");
    public static final By ADDRESS = By.cssSelector("#input-payment-address-1");
    public static final By CITY = By.cssSelector("#input-payment-city");
    public static final By ZIP_CODE = By.cssSelector("#input-payment-postcode");
    public static final By COUNTRY = By.cssSelector("#input-payment-country");
    public static final By REGION = By.cssSelector("#input-payment-zone");

}
