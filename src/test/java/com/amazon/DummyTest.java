package com.amazon;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.net.URL;
import java.time.Duration;

public class DummyTest {
    AndroidDriver driver;

    @BeforeMethod
    public void setup() throws Exception {

        UiAutomator2Options options = new UiAutomator2Options();

        options.setDeviceName("Android");
        options.setPlatformName("Android");
        options.setAutomationName("UiAutomator2");

        options.setAppPackage(
                "in.amazon.mShop.android.shopping"
        );

        options.setAppWaitActivity("*");
        options.setNoReset(true);

        driver = new AndroidDriver(
                new URL("http://127.0.0.1:4723"),
                options
        );
    }

    @Test
    public void searchForItem() {

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(20)
        );

        // Step 1: Click search bar
        WebElement searchBar = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.id(
                                "in.amazon.mShop.android.shopping:id/chrome_search_hint_view"
                        )
                )
        );

        searchBar.click();

        // Step 2: Locate actual search input
        WebElement searchInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        AppiumBy.className("android.widget.EditText")
                )
        );

        // Step 3: Enter product name
        searchInput.sendKeys("laptop");

        // Step 4: Press Enter using Android key event
        driver.pressKey(
                new KeyEvent(AndroidKey.ENTER)
        );
        // Step 5: Locate search text on the NEW screen
        WebElement searchResult = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        AppiumBy.id(
                                "in.amazon.mShop.android.shopping:id/chrome_search_hint_view"
                        )
                )
        );
        System.out.println("Laptop search executed successfully!");

        // Step 6: Verify search text
        Assert.assertEquals(
                searchResult.getText().trim(),
                "laptop",
                "Search text does not match!"
        );
        System.out.println("TEST PASSED: Laptop search verified!");
    }
    @Test
    public void searchLaptopAndVerifyProduct() {

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(20)
        );

        // Step 1: Click Amazon search bar
        WebElement searchBar = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.id(
                                "in.amazon.mShop.android.shopping:id/chrome_search_hint_view"
                        )
                )
        );

        searchBar.click();

        // Step 2: Locate search input
        WebElement searchInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        AppiumBy.className("android.widget.EditText")
                )
        );

        // Step 3: Search for laptop
        searchInput.sendKeys("laptop");

        driver.pressKey(
                new KeyEvent(AndroidKey.ENTER)
        );

        // Step 4: Verify search text
        WebElement searchResult = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        AppiumBy.id(
                                "in.amazon.mShop.android.shopping:id/chrome_search_hint_view"
                        )
                )
        );

        Assert.assertEquals(
                searchResult.getText().trim(),
                "laptop",
                "Search text does not match!"
        );

        System.out.println("Laptop search verified!");

        // Step 5: Find the MacBook product
        WebElement productTitle = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.androidUIAutomator(
                                "new UiSelector().textContains(\"Apple 2026 MacBook Neo\")"
                        )
                )
        );

        // Step 6: Click the product
        productTitle.click();

        // Step 7: Verify product title
        WebElement productDetailsTitle = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        AppiumBy.androidUIAutomator(
                                "new UiSelector().textContains(\"MacBook Neo\")"
                        )
                )
        );

        String actualTitle = productDetailsTitle.getText();

        Assert.assertTrue(
                actualTitle.contains("MacBook Neo"),
                "Product title verification failed!"
        );

        System.out.println("Product Title: " + actualTitle);
        System.out.println("TEST PASSED: Product details verified!");
    }
    @AfterMethod(alwaysRun = true)
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}
