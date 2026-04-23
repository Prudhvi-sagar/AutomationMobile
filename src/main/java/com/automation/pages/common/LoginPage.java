package com.automation.pages.common;

import com.automation.base.BasePage;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.WebElement;

/**
 * LoginPage — Sauce Labs My Demo App
 *
 * Real element IDs sourced from:
 * https://github.com/saucelabs/my-demo-app-android/blob/main/app/src/main/res/layout/fragment_login.xml
 *
 * Valid credentials: any email except alice@example.com (locked)
 * e.g. bod@example.com / 10203040
 */
public class LoginPage extends BasePage {

    // Email / username input field
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/nameET")
    private WebElement emailField;

    // Password input field
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/passwordET")
    private WebElement passwordField;

    // LOGIN button
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/loginBtn")
    private WebElement loginButton;

    // Error shown when username is empty or account is locked
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/nameErrorTV")
    private WebElement usernameError;

    // Error shown when password is empty
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/passwordErrorTV")
    private WebElement passwordError;

    // Shortcut: tap to auto-fill first preset credential pair (bod@example.com /
    // 10203040)
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/username1TV")
    private WebElement presetUsername1;

    // Hamburger menu icon on the top toolbar
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/menuIV")
    private WebElement hamburgerMenu;

    // "Log In" item inside the navigation drawer
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Log In']")
    private WebElement logInMenuItem;

    public LoginPage(AndroidDriver driver) {
        super(driver);
    }

    /**
     * Navigates to the login screen via the hamburger menu.
     * The app always opens to the Products catalog; login requires
     * opening the drawer and tapping "Log In".
     */
    public void navigateToLoginScreen() {
        click(hamburgerMenu);
        click(logInMenuItem);
    }

    public void enterEmail(String email) {
        type(emailField, email);
    }

    public void enterPassword(String password) {
        type(passwordField, password);
    }

    public void tapLogin() {
        click(loginButton);
    }

    /** Navigates to login screen then logs in. */
    public void login(String email, String password) {
        navigateToLoginScreen();
        enterEmail(email);
        enterPassword(password);
        tapLogin();
    }

    /**
     * Fastest login: taps the pre-filled shortcut on screen
     * (auto-fills bod@example.com / 10203040) then taps LOGIN.
     */
    public void loginWithPreset() {
        click(presetUsername1);
        click(loginButton);
    }

    public boolean isUsernameErrorDisplayed() {
        return isDisplayed(usernameError);
    }

    public boolean isPasswordErrorDisplayed() {
        return isDisplayed(passwordError);
    }

    public String getUsernameError() {
        return getText(usernameError);
    }

    public String getPasswordError() {
        return getText(passwordError);
    }
}
