package com.automation.pages.customer;

import com.automation.base.BasePage;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.WebElement;

/**
 * CheckoutPage — the checkout/address form screen.
 *
 * Real element IDs confirmed via live adb uiautomator dump from emulator-5554.
 *
 * Screen appears after tapping "Proceed To Checkout" from the cart.
 * User fills shipping address then taps "To Payment" to confirm.
 */
public class CheckoutPage extends BasePage {

    // Page title "Checkout"
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/checkoutTitleTV")
    private WebElement checkoutTitle;

    // Full name field
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/fullNameET")
    private WebElement fullNameField;

    // Address line 1
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/address1ET")
    private WebElement address1Field;

    // Address line 2 (optional)
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/address2ET")
    private WebElement address2Field;

    // City
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/cityET")
    private WebElement cityField;

    // Zip / postal code
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/zipET")
    private WebElement zipField;

    // State / province
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/stateET")
    private WebElement stateField;

    // Country
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/countryET")
    private WebElement countryField;

    // "To Payment" button — confirms checkout and proceeds to payment
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/paymentBtn")
    private WebElement toPaymentButton;

    public CheckoutPage(AndroidDriver driver) {
        super(driver);
    }

    /** Returns true when the Checkout title is visible. */
    public boolean isCheckoutPageLoaded() {
        return isDisplayed(checkoutTitle);
    }

    /**
     * Fills the shipping address form with the provided values.
     * Fields are cleared before typing.
     */
    public void fillShippingAddress(String fullName, String address1,
            String city, String zip,
            String state, String country) {
        type(fullNameField, fullName);
        type(address1Field, address1);
        type(cityField, city);
        type(zipField, zip);
        type(stateField, state);
        type(countryField, country);
    }

    /** Taps "To Payment" to confirm the order. */
    public void tapToPayment() {
        click(toPaymentButton);
    }
}
