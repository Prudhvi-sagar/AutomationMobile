package com.automation.pages.customer;

import com.automation.base.BasePage;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.WebElement;

/**
 * ProductCatalogPage — the main product listing screen shown after login.
 *
 * Real element IDs sourced from:
 * https://github.com/saucelabs/my-demo-app-android/blob/main/app/src/main/res/layout/fragment_product_catalog.xml
 * https://github.com/saucelabs/my-demo-app-android/blob/main/app/src/main/res/layout/item_products.xml
 */
public class CustomerHomePage extends BasePage {

    // Title label "Products" at top of catalog screen
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/productTV")
    private WebElement catalogTitle;

    // RecyclerView holding all product cards
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/productRV")
    private WebElement productRecyclerView;

    // Cart icon in the header — tap to open cart
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/cartRL")
    private WebElement cartIcon;

    // Cart item count badge
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/cartTV")
    private WebElement cartCountBadge;

    // Sort icon in toolbar (filter products by price/name)
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/sortIV")
    private WebElement sortIcon;

    // First product image in the list — tap to open its detail screen
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/productIV")
    private WebElement firstProductImage;

    // First product name label
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/titleTV")
    private WebElement firstProductTitle;

    public CustomerHomePage(AndroidDriver driver) {
        super(driver);
    }

    /**
     * Returns true when the "Products" title is visible — confirms login succeeded.
     */
    public boolean isProductCatalogLoaded() {
        return isDisplayed(catalogTitle);
    }

    public boolean isProductListVisible() {
        return isDisplayed(productRecyclerView);
    }

    public String getFirstProductName() {
        return getText(firstProductTitle);
    }

    /** Taps the first product card to open its detail screen. */
    public void openFirstProduct() {
        click(firstProductImage);
    }

    /** Opens the shopping cart. */
    public void openCart() {
        click(cartIcon);
    }

    public String getCartItemCount() {
        return getText(cartCountBadge);
    }

    /**
     * Opens the sort dialog (Name A→Z, Name Z→A, Price Low→High, Price High→Low).
     */
    public void openSortDialog() {
        click(sortIcon);
    }
}
