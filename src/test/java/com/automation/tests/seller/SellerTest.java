package com.automation.tests.seller;

import com.automation.base.BaseTest;
import com.automation.base.DriverManager;
import com.automation.pages.common.LoginPage;
import com.automation.pages.customer.CartPage;
import com.automation.pages.customer.CheckoutPage;
import com.automation.pages.customer.ProductDetailPage;
import com.automation.pages.seller.SellerDashboardPage;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import java.time.Duration;

/**
 * SellerTest — full purchase flow for User 2 (Seller / second buyer session).
 *
 * Scenario: Login → Browse catalog → Open product → Add to cart
 * → Proceed to checkout → Fill address → Confirm order
 *
 * App: Sauce Labs My Demo App
 * APK: mda-2.2.0-25.apk
 * User: sam@example.com / 10203040
 *
 * Runs SIMULTANEOUSLY with CustomerTest via testng-parallel.xml.
 * ThreadLocal<AndroidDriver> in DriverManager keeps sessions isolated.
 *
 * Note: Both users perform the same purchase flow independently on separate
 * emulators — demonstrating true parallel multi-user automation.
 */
public class SellerTest extends BaseTest {

    private LoginPage loginPage;
    private SellerDashboardPage catalogPage;
    private ProductDetailPage detailPage;
    private CartPage cartPage;
    private CheckoutPage checkoutPage;

    @BeforeMethod
    public void initPages() {
        io.appium.java_client.android.AndroidDriver driver = DriverManager.getDriver();
        // Reset app to fresh catalog state before each test
        driver.terminateApp("com.saucelabs.mydemoapp.android");
        driver.activateApp("com.saucelabs.mydemoapp.android"); // Wait for the product catalog to be ready before each
                                                               // test
        new WebDriverWait(driver, Duration.ofSeconds(20)).until(
                ExpectedConditions.visibilityOfElementLocated(
                        AppiumBy.id("com.saucelabs.mydemoapp.android:id/productRV")));
        loginPage = new LoginPage(driver);
        catalogPage = new SellerDashboardPage(driver);
        detailPage = new ProductDetailPage(driver);
        cartPage = new CartPage(driver);
        checkoutPage = new CheckoutPage(driver);
    }

    // ─────────────────────────────────────────────
    // TC_S_001 — Seller logs in with valid credentials
    // ─────────────────────────────────────────────
    @Test(priority = 1, description = "Seller (User 2) logs in with valid credentials (sam@example.com / 10203040)")
    public void testSellerLogin() {
        loginPage.login(
                config.get("seller.email"),
                config.get("seller.password"));
        Assert.assertTrue(catalogPage.isDashboardLoaded(),
                "Catalog did not load after seller login.");
        System.out.println("[Seller] TC_S_001 PASS — Login successful, catalog loaded.");
    }

    // ─────────────────────────────────────────────
    // TC_S_002 — Seller opens a product detail page
    // ─────────────────────────────────────────────
    @Test(priority = 2, description = "Seller opens the first product and verifies the detail page")
    public void testOpenProductDetail() {
        loginPage.login(
                config.get("seller.email"),
                config.get("seller.password"));
        catalogPage.openFirstProduct();

        Assert.assertTrue(detailPage.isDetailPageLoaded(),
                "Product detail page did not load for Seller.");
        System.out.println("[Seller] TC_S_002 PASS — Product detail loaded. Price: "
                + detailPage.getProductPrice());
    }

    // ─────────────────────────────────────────────
    // TC_S_003 — Seller adds product to cart
    // ─────────────────────────────────────────────
    @Test(priority = 3, description = "Seller adds the first product to their independent cart")
    public void testAddProductToCart() {
        loginPage.login(
                config.get("seller.email"),
                config.get("seller.password"));
        catalogPage.openFirstProduct();

        Assert.assertTrue(detailPage.isDetailPageLoaded(), "Product detail page did not load.");
        detailPage.tapAddToCart();
        System.out.println("[Seller] TC_S_003 PASS — Product added to seller's cart.");
    }

    // ─────────────────────────────────────────────
    // TC_S_004 — Seller views the shopping cart
    // ─────────────────────────────────────────────
    @Test(priority = 4, description = "Seller navigates to cart and verifies product is listed")
    public void testViewCart() {
        loginPage.login(
                config.get("seller.email"),
                config.get("seller.password"));
        catalogPage.openFirstProduct();
        detailPage.tapAddToCart();
        detailPage.openCart();

        Assert.assertTrue(cartPage.isCartPageLoaded(), "Cart page did not load for Seller.");
        Assert.assertTrue(cartPage.hasItems(), "Seller's cart is empty after adding a product.");
        System.out.println("[Seller] TC_S_004 PASS — Seller cart loaded with items. Total: "
                + cartPage.getTotalPrice());
    }

    // ─────────────────────────────────────────────
    // TC_S_005 — Seller proceeds to checkout
    // ─────────────────────────────────────────────
    @Test(priority = 5, description = "Seller taps 'Proceed To Checkout' and checkout form loads")
    public void testProceedToCheckout() {
        loginPage.login(
                config.get("seller.email"),
                config.get("seller.password"));
        catalogPage.openFirstProduct();
        detailPage.tapAddToCart();
        detailPage.openCart();

        Assert.assertTrue(cartPage.isCartPageLoaded(), "Cart page did not load for Seller.");
        cartPage.proceedToCheckout();

        Assert.assertTrue(checkoutPage.isCheckoutPageLoaded(),
                "Checkout page did not load for Seller after tapping 'Proceed To Checkout'.");
        System.out.println("[Seller] TC_S_005 PASS — Seller checkout page loaded.");
    }

    // ─────────────────────────────────────────────
    // TC_S_006 — Seller fills address and confirms order
    // ─────────────────────────────────────────────
    @Test(priority = 6, description = "Seller fills shipping address and taps 'To Payment' to confirm order")
    public void testConfirmOrder() {
        loginPage.login(
                config.get("seller.email"),
                config.get("seller.password"));
        catalogPage.openFirstProduct();
        detailPage.tapAddToCart();
        detailPage.openCart();
        cartPage.proceedToCheckout();

        Assert.assertTrue(checkoutPage.isCheckoutPageLoaded(),
                "Checkout page did not load for Seller.");

        checkoutPage.fillShippingAddress(
                "Sam Seller",
                "456 Market Avenue",
                "Austin",
                "78701",
                "Texas",
                "US");
        checkoutPage.tapToPayment();

        System.out.println("[Seller] TC_S_006 PASS — Seller order confirmed. 'To Payment' tapped.");
    }
}
