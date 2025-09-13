package com.miusuario.ejercicio1.utils;

import net.serenitybdd.core.pages.WebElementFacade;

import static org.assertj.core.api.Assertions.assertThat;

public class AssertionsUtils {

    /**
     * Verifies that an element is visible on the page.
     * Useful to ensure the element is rendered and accessible to the user.
     *
     * @param element Web element expected to be visible.
     */
    public static void assertElementIsVisible(WebElementFacade element) {
        assertThat(element.isVisible())
                .as("Expected the element to be visible.")
                .isTrue();
    }

    /**
     * Verifies that a given text contains the expected substring.
     * Ideal for validating partial messages, labels, or dynamic content.
     *
     * @param actualText The full text obtained.
     * @param expectedSubstring The substring expected to be found within the text.
     */
    public static void assertTextContains(String actualText, String expectedSubstring) {
        assertThat(actualText)
                .as("Expected the text to contain: '%s'", expectedSubstring)
                .contains(expectedSubstring);
    }

    /**
     * Verifies that the exact text of an element matches the expected text.
     * Used to validate static texts or texts that must be exactly equal.
     *
     * @param element Web element whose text will be verified.
     * @param expectedText The exact text expected to be found in the element.
     */
    public static void assertTextEquals(WebElementFacade element, String expectedText) {
        assertThat(element.getText().trim())
                .as("Expected the element's text to be exactly: '%s'", expectedText)
                .isEqualTo(expectedText);
    }

    /**
     * Verifies that the text of an element contains the expected substring.
     * Useful to validate partial texts within labels or messages.
     *
     * @param element Web element whose text will be checked.
     * @param expectedSubstring The substring that should be present in the element's text.
     */
    public static void assertElementTextContains(WebElementFacade element, String expectedSubstring) {
        assertThat(element.getText())
                .as("Expected the element's text to contain: '%s'", expectedSubstring)
                .contains(expectedSubstring);
    }

    /**
     * Verifies that an element is enabled for interaction.
     * Used to validate that buttons, inputs, or other controls are active.
     *
     * @param element Web element expected to be enabled.
     */
    public static void assertElementIsEnabled(WebElementFacade element) {
        assertThat(element.isEnabled())
                .as("Expected the element to be enabled.")
                .isTrue();
    }
}


