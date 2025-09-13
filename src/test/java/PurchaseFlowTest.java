import com.miusuario.ejercicio1.CheckoutPage;
import com.miusuario.ejercicio1.HomePage;
import com.miusuario.ejercicio1.HomePageLocators;
import io.github.bonigarcia.wdm.WebDriverManager;
import net.serenitybdd.junit.runners.SerenityRunner;
import net.thucydides.core.annotations.Managed;
import net.thucydides.core.annotations.Steps;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.openqa.selenium.WebDriver;

@RunWith(SerenityRunner.class)
public class PurchaseFlowTest {

    @Managed(driver = "chrome")
    WebDriver driver;

    @Steps
    HomePage homePage;

    @Steps
    CheckoutPage checkoutPage;

    @Test
    public void userShouldCompletePurchaseAsGuest() {
        WebDriverManager.chromedriver().driverVersion("140.0.7339.128").setup();

        // Abrir home y agregar productos al carrito
        homePage.open();
        homePage.assertDropdownVisible(HomePageLocators.DROPDOWN_TABLETS);
        homePage.clickOnTabletsDropdown();
        homePage.clickOnAddFirstProduct();

        homePage.assertDropdownVisible(HomePageLocators.DROPDOWN_PHONES);
        homePage.clickOnLaptopsDropdown();
        homePage.clickOnAddSecondProduct();

        homePage.openCart();

        // flujo del checkout
        checkoutPage.goToCheckout();
        checkoutPage.selectGuestCheckout();
        checkoutPage.fillBillingDetails();
        checkoutPage.continueShippingMethod();
        checkoutPage.agreeToTerms();
        checkoutPage.continuePaymentMethod();
        checkoutPage.confirmOrder();

        assert checkoutPage.isOrderPlaced();
    }
}




