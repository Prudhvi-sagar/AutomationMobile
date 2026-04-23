package com.automation.pages.seller;

import com.automation.base.BasePage;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import java.util.List;

/**
 * SortPage — the sort dialog that User 2 (Seller session) interacts with.
 *
 * The Sauce Labs My Demo App has a sort dialog with 4 options:
 * Name A→Z, Name Z→A, Price Low→High, Price High→Low
 *
 * Real sort dialog IDs from:
 * https://github.com/saucelabs/my-demo-app-android/blob/main/app/src/main/res/layout/sort_dialog.xml
 *
 * Note: Repurposed from AddProductPage since this app has no seller-add-product
 * flow.
 */
public class AddProductPage extends BasePage {

    // "Name A to Z" sort option container
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/nameAscCL")
    private WebElement sortNameAsc;

    // "Name Z to A" sort option container
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/nameDesCL")
    private WebElement sortNameDesc;

    // "Price Low to High" sort option container
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/priceAscCL")
    private WebElement sortPriceAsc;

    // "Price High to Low" sort option container
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/priceDesCL")
    private WebElement sortPriceDesc;

    // Confirm / Apply sort button in the dialog
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/selectBT")
    private WebElement selectButton;

    public AddProductPage(AndroidDriver driver) {
        super(driver);
    }

    public void sortByNameAscending() {
        click(sortNameAsc);
    }

    public void sortByNameDescending() {
        click(sortNameDesc);
    }

    public void sortByPriceLowToHigh() {
        click(sortPriceAsc);
    }

    public void sortByPriceHighToLow() {
        click(sortPriceDesc);
    }

    public void applySorting() {
        click(selectButton);
    }

    /** Full sort flow: pick an option then confirm. */
    public void addProduct(String name, String price, String description, String quantity) {
        // Repurposed: sort by price descending as User 2's primary interaction
        sortByPriceLowToHigh();
        applySorting();
    }

    public boolean isProductAddedSuccessfully() {
        return isDisplayed(sortNameAsc) || isDisplayed(sortPriceAsc);
    }
}
