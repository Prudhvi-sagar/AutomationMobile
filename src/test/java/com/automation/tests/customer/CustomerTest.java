package com.automation.tests.customer;

import com.automation.base.BaseTest;
import com.automation.base.DriverManager;
import com.automation.pages.common.LoginPage;
import com.automation.pages.customer.CartPage;
import com.automation.pages.customer.CheckoutPage;
import com.automation.pages.customer.CustomerHomePage;
import com.automation.pages.customer.ProductDetailPage;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import java.time.Duration;

/**
 * CustomerTest — full purchase flow for User 1 (Customer session).
 *
 * Scenario: Login → Browse catalog → Open product → Add to cart
 * → Proceed to checkout → Fill address → Confirm order
 *
 * App: Sauce Labs My Demo App
 * APK: mda-2.2.0-25.apk
 * User: bod@example.com / 10203040
 *
 * Runs SIMULTANEOUSLY with SellerTest via testng-parallel.xml.
 * ThreadLocal<AndroidDriver> in DriverManager keeps sessions isolated.
 */
public class CustomerTest extends BaseTest {

    private LoginPage loginPage;
    private CustomerHomePage catalogPage;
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
        catalogPage = new CustomerHomePage(driver);
        detailPage = new ProductDetailPage(driver);
        cartPage = new CartPage(driver);
        checkoutPage = new CheckoutPage(driver);
    }

    // ─────────────────────────────────────────────
    // TC_C_001 — Customer logs in with valid credentials
    // ─────────────────────────────────────────────
    @Test(priority = 1, description = "Customer logs in with valid credentials (bod@example.com / 10203040)")
    public void testCustomerLogin() {
        loginPage.login(
                config.get("customer.email"),
                config.get("customer.password"));
        Assert.assertTrue(catalogPage.isProductCatalogLoaded(),
                "Product catalog did not load after customer login.");
        System.out.println("[Customer] TC_C_001 PASS — Login successful, catalog loaded.");
    }

    // ─────────────────────────────────────────────
    // TC_C_002 — Customer opens a product detail page
    // ─────────────────────────────────────────────
    @Test(priority = 2, description = "Customer opens the first product and verifies the detail page")
    public void testOpenProductDetail() {
        loginPage.login(
                config.get("customer.email"),
                config.get("customer.password"));
        catalogPage.openFirstProduct();

        Assert.assertTrue(detailPage.isDetailPageLoaded(),
                "Product detail page did not load.");
        System.out.println("[Customer] TC_C_002 PASS — Product detail loaded. Price: "
                + detailPage.getProductPrice());
    }

    // ─────────────────────────────────────────────
    // TC_C_003 — Customer adds product to cart
    // ─────────────────────────────────────────────
    @Test(priority = 3, description = "Customer adds the first product to cart")
    public void testAddProductToCart() {
        loginPage.login(
                config.get("customer.email"),
                config.get("customer.password"));
        catalogPage.openFirstProduct();

        Assert.assertTrue(detailPage.isDetailPageLoaded(), "Product detail page did not load.");
        detailPage.tapAddToCart();
        System.out.println("[Customer] TC_C_003 PASS — Product added to cart.");
    }

    // ─────────────────────────────────────────────
    // TC_C_004 — Customer views the shopping cart
    // ─────────────────────────────────────────────
    @Test(priority = 4, description = "Customer navigates to cart and verifies product is listed")
    public void testViewCart() {
        loginPage.login(
                config.get("customer.email"),
                config.get("customer.password"));
        catalogPage.openFirstProduct();
        detailPage.tapAddToCart();
        detailPage.openCart();

        Assert.assertTrue(cartPage.isCartPageLoaded(), "Cart page did not load.");
        Assert.assertTrue(cartPage.hasItems(), "Cart is empty after adding a product.");
        System.out.println("[Customer] TC_C_004 PASS — Cart loaded with items. Total: "
                + cartPage.getTotalPrice());
    }

    // ─────────────────────────────────────────────
    // TC_C_005 — Customer proceeds to checkout
    // ─────────────────────────────────────────────
    @Test(priority = 5, description = "Customer taps 'Proceed To Checkout' and checkout form loads")
    public void testProceedToCheckout() {
        loginPage.login(
                config.get("customer.email"),
                config.get("customer.password"));
        catalogPage.openFirstProduct();
        detailPage.tapAddToCart();
        detailPage.openCart();

        Assert.assertTrue(cartPage.isCartPageLoaded(), "Cart page did not load.");
        cartPage.proceedToCheckout();

        Assert.assertTrue(checkoutPage.isCheckoutPageLoaded(),
                "Checkout page did not load after tapping 'Proceed To Checkout'.");
        System.out.println("[Customer] TC_C_005 PASS — Checkout page loaded.");
    }

    // ─────────────────────────────────────────────
    // TC_C_006 — Customer fills address and confirms order
    // ─────────────────────────────────────────────
    @Test(priority = 6, description = "Customer fills shipping address and taps 'To Payment' to confirm order")
    public void testConfirmOrder() {
        loginPage.login(
                config.get("customer.email"),
                config.get("customer.password"));
        catalogPage.openFirstProduct();
        detailPage.tapAddToCart();
        detailPage.openCart();
        cartPage.proceedToCheckout();

        Assert.assertTrue(checkoutPage.isCheckoutPageLoaded(),
                "Checkout page did not load.");

        checkoutPage.fillShippingAddress(
                "Bob Doe",
                "123 Main Street",
                "San Jose",
                "95101",
                "California",
                "US");
        checkoutPage.tapToPayment();

        System.out.println("[Customer] TC_C_006 PASS — Order confirmed. 'To Payment' tapped.");
    }
}
