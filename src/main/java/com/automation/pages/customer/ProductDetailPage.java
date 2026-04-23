package com.automation.pages.customer;

import com.automation.base.BasePage;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.WebElement;

/**
 * ProductDetailPage — shown when the user taps a product from the catalog.
 *
 * Real element IDs sourced from:
 * https://github.com/saucelabs/my-demo-app-android/blob/main/app/src/main/res/layout/fragment_product_detail.xml
 */
public class ProductDetailPage extends BasePage {

    // Breadcrumb / page header showing "Products"
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/productTV")
    private WebElement pageHeader;

    // Product name on the detail screen
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/productTV")
    private WebElement productName;

    // Product price label
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/priceTV")
    private WebElement productPrice;

    // Minus button (decrease quantity)
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/minusIV")
    private WebElement minusButton;

    // Current quantity counter
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/noTV")
    private WebElement quantityCount;

    // Plus button (increase quantity)
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/plusIV")
    private WebElement plusButton;

    // "Add To Cart" button
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/cartBt")
    private WebElement addToCartButton;

    // Cart icon in header
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/cartRL")
    private WebElement cartIcon;

    public ProductDetailPage(AndroidDriver driver) {
        super(driver);
    }

    /** Returns true when the product detail screen is fully loaded. */
    public boolean isDetailPageLoaded() {
        return isDisplayed(pageHeader);
    }

    public String getProductName() {
        return getText(productName);
    }

    public String getProductPrice() {
        return getText(productPrice);
    }

    public String getQuantity() {
        return getText(quantityCount);
    }

    public void increaseQuantity() {
        click(plusButton);
    }

    public void decreaseQuantity() {
        click(minusButton);
    }

    /** Adds the product (with current selected quantity) to cart. */
    public void tapAddToCart() {
        click(addToCartButton);
    }

    /** Opens the shopping cart from the header icon. */
    public void openCart() {
        click(cartIcon);
    }
}
