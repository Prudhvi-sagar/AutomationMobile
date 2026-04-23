package com.automation.pages.customer;

import com.automation.base.BasePage;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.WebElement;

/**
 * CartPage — the shopping cart screen.
 *
 * Real element IDs sourced from:
 * https://github.com/saucelabs/my-demo-app-android/blob/main/app/src/main/res/layout/fragment_cart.xml
 */
public class CartPage extends BasePage {

    // "My Cart" title
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/productTV")
    private WebElement cartTitle;

    // RecyclerView listing cart items
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/productRV")
    private WebElement cartItemsRecyclerView;

    // Shown when cart is empty
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/noItemCL")
    private WebElement emptyCartContainer;

    // "Go Shopping" button — visible only when cart is empty
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/shoppingBt")
    private WebElement goShoppingButton;

    // "Proceed To Checkout" button at bottom of cart
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/cartBt")
    private WebElement proceedToCheckoutButton;

    // Total price label
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/totalPriceTV")
    private WebElement totalPriceLabel;

    public CartPage(AndroidDriver driver) {
        super(driver);
    }

    /** Returns true when "My Cart" title is visible. */
    public boolean isCartPageLoaded() {
        return isDisplayed(cartTitle);
    }

    /** Returns true if there are items in the cart. */
    public boolean hasItems() {
        return isDisplayed(cartItemsRecyclerView);
    }

    /** Returns true when the cart is empty. */
    public boolean isCartEmpty() {
        return isDisplayed(emptyCartContainer);
    }

    /** Gets the total price text (e.g. "$29.99"). */
    public String getTotalPrice() {
        return getText(totalPriceLabel);
    }

    /** Taps "Proceed To Checkout". */
    public void proceedToCheckout() {
        click(proceedToCheckoutButton);
    }

    /** Taps "Go Shopping" when cart is empty — navigates back to catalog. */
    public void goShopping() {
        click(goShoppingButton);
    }
}
