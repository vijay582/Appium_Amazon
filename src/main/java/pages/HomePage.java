package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.DriverManager;

import java.time.Duration;

public class HomePage extends BasePage {
    private final By searchBar = AppiumBy.id(
            "in.amazon.mShop.android.shopping:id/chrome_search_hint_view"
    );

    private final By searchInput = AppiumBy.className(
            "android.widget.EditText"
    );

    public void searchProduct(String productName) {

        click(searchBar);

        enterText(searchInput, productName);

        driver.pressKey(
                new KeyEvent(AndroidKey.ENTER)
        );

        System.out.println(
                "Product search completed: " + productName
        );
    }
}
