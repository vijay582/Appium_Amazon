package pages;

import config.ConfigReader;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.DriverManager;

import java.time.Duration;

public class BasePage {
    protected AndroidDriver driver;
    protected WebDriverWait wait;

    public BasePage() {

        driver = DriverManager.getDriver();

        int timeout = Integer.parseInt(
                ConfigReader.getProperty("explicitWait")
        );

        wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(timeout)
        );
    }

    // Reusable click method
    protected void click(By locator) {

        wait.until(
                ExpectedConditions.elementToBeClickable(locator)
        ).click();
    }

    // Reusable sendKeys method
    protected void enterText(By locator, String text) {

        WebElement element = wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator)
        );

        element.sendKeys(text);
    }

    // Reusable getText method
    protected String getText(By locator) {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator)
        ).getText();
    }

    // Reusable isDisplayed method
    protected boolean isDisplayed(By locator) {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator)
        ).isDisplayed();
    }
}
