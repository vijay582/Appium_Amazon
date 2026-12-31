package pages;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.DriverManager;

import java.time.Duration;

public class SearchResultsPage extends BasePage {
    private final By searchText = AppiumBy.id(
            "in.amazon.mShop.android.shopping:id/chrome_search_hint_view"
    );

    private final By macBookProduct = AppiumBy.androidUIAutomator(
            "new UiSelector().textContains(\"Apple 2026 MacBook Neo\")"
    );

    private final By productTitle = AppiumBy.androidUIAutomator(
            "new UiSelector().textContains(\"MacBook Neo\")"
    );

    public String getSearchText() {
        return getText(searchText).trim();
    }

    public void clickMacBookProduct() {
        click(macBookProduct);
    }

    public String getProductTitle() {
        return getText(productTitle);
    }
}
