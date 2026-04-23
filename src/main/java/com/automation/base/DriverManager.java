package com.automation.base;

import com.automation.config.ConfigReader;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import java.net.MalformedURLException;
import java.net.URL;
import java.nio.file.Paths;
import java.time.Duration;

/**
 * DriverManager creates and manages AndroidDriver instances.
 * Uses a ThreadLocal to ensure each parallel thread (customer/seller)
 * has its own isolated driver instance.
 *
 * App: Sauce Labs My Demo App
 * Package : com.saucelabs.mydemoapp.android
 * Launcher : com.saucelabs.mydemoapp.android.view.activities.SplashActivity
 * Wait For : com.saucelabs.mydemoapp.android.view.activities.LoginActivity
 */
public class DriverManager {

    // ThreadLocal ensures customer and seller drivers don't interfere
    private static final ThreadLocal<AndroidDriver> driverThreadLocal = new ThreadLocal<>();

    /**
     * Initializes the AndroidDriver for a given role (customer or seller).
     * Each role reads its own config prefix and connects to its own Appium server
     * port.
     *
     * @param role "customer" or "seller"
     */
    public static void initDriver(String role) {
        ConfigReader config = ConfigReader.getInstance();
        String prefix = role.toLowerCase() + ".";

        UiAutomator2Options options = new UiAutomator2Options();
        options.setDeviceName(config.get(prefix + "device.name"));
        options.setUdid(config.get(prefix + "udid"));
        options.setPlatformVersion(config.get(prefix + "platform.version"));
        options.setApp(Paths.get(config.get(prefix + "app.path"))
                .toAbsolutePath().toString());
        options.setAppPackage(config.get(prefix + "app.package"));
        options.setAppActivity(config.get(prefix + "app.activity"));

        // Increase UiAutomator2 server launch timeout for slower emulators
        options.setCapability("appium:uiautomator2ServerLaunchTimeout", 120000);
        options.setCapability("appium:uiautomator2ServerInstallTimeout", 120000);

        options.setNoReset(true); // keep app data — tests navigate to login via hamburger menu
        options.setAutomationName(config.get(prefix + "automation.name"));
        options.setNewCommandTimeout(Duration.ofSeconds(60));

        try {
            URL serverUrl = new URL(config.get(prefix + "appium.server.url"));
            AndroidDriver driver = new AndroidDriver(serverUrl, options);
            driver.manage().timeouts()
                    .implicitlyWait(Duration.ofSeconds(config.getInt(prefix + "implicit.wait")));
            driverThreadLocal.set(driver);
        } catch (MalformedURLException e) {
            throw new RuntimeException("Invalid Appium server URL for role: " + role, e);
        }
    }

    /**
     * Returns the driver for the current thread.
     */
    public static AndroidDriver getDriver() {
        AndroidDriver driver = driverThreadLocal.get();
        if (driver == null) {
            throw new IllegalStateException("Driver not initialized. Call initDriver(role) first.");
        }
        return driver;
    }

    /**
     * Quits and cleans up the driver for the current thread.
     */
    public static void quitDriver() {
        AndroidDriver driver = driverThreadLocal.get();
        if (driver != null) {
            driver.quit();
            driverThreadLocal.remove();
        }
    }

}
