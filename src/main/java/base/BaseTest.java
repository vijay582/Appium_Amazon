package base;

import config.ConfigReader;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utils.DriverManager;

import java.net.URL;
import java.util.HashMap;
import java.util.Map;

public class BaseTest {

    @BeforeMethod
    public void setup() throws Exception {

        UiAutomator2Options options = new UiAutomator2Options();

        options.setPlatformName(
                ConfigReader.getProperty("platformName")
        );

        options.setAutomationName(
                ConfigReader.getProperty("automationName")
        );

        options.setDeviceName(
                ConfigReader.getProperty("deviceName")
        );

        options.setUdid(
                ConfigReader.getProperty("udid")
        );

        options.setAppPackage(
                ConfigReader.getProperty("appPackage")
        );

        options.setAppWaitActivity(
                ConfigReader.getProperty("appWaitActivity")
        );

        options.setNoReset(
                Boolean.parseBoolean(
                        ConfigReader.getProperty("noReset")
                )
        );

        AndroidDriver driver = new AndroidDriver(
                new URL(ConfigReader.getProperty("appiumServerURL")),
                options
        );

        DriverManager.setDriver(driver);

        // Bring Amazon to foreground
        Map<String, Object> params = new HashMap<>();

        params.put(
                "appId",
                ConfigReader.getProperty("appPackage")
        );

        driver.executeScript("mobile: activateApp", params);

        System.out.println("Amazon launched successfully!");

    }
}
