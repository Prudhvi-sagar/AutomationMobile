package com.automation.pages.seller;

import com.automation.base.BasePage;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.WebElement;

/**
 * SellerDashboardPage — reused as the Product Catalog screen for User 2 (Seller
 * session).
 *
 * In the Sauce Labs My Demo App, both users (customer + seller) use the same
 * app.
 * This page represents User 2's catalog screen, used to demonstrate a separate
 * independent session running in parallel.
 *
 * Real element IDs from:
 * https://github.com/saucelabs/my-demo-app-android/blob/main/app/src/main/res/layout/fragment_product_catalog.xml
 */
public class SellerDashboardPage extends BasePage {

    // "Products" title label — confirms catalog screen is loaded
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/productTV")
    private WebElement catalogTitle;

    // Product list RecyclerView
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/productRV")
    private WebElement productRecyclerView;

    // Sort icon in toolbar
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/sortIV")
    private WebElement sortIcon;

    // Cart icon in header
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/cartRL")
    private WebElement cartIcon;

    // Cart item count badge
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/cartTV")
    private WebElement cartCountBadge;

    // First product image — tap to open detail
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/productIV")
    private WebElement firstProductImage;

    public SellerDashboardPage(AndroidDriver driver) {
        super(driver);
    }

    /** Returns true when the catalog screen is loaded. */
    public boolean isDashboardLoaded() {
        return isDisplayed(catalogTitle);
    }

    public boolean isProductListVisible() {
        return isDisplayed(productRecyclerView);
    }

    public void tapAddProduct() {
        click(sortIcon); // User2 sorts products (no seller-add-product in this app)
    }

    public boolean isMyProductsListVisible() {
        return isDisplayed(productRecyclerView);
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

    /** Opens the sort dialog. */
    public void openSortDialog() {
        click(sortIcon);
    }
}
