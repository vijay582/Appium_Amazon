package listeners;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestResult;
import utils.DriverManager;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.text.SimpleDateFormat;
import java.util.Date;

public class TestListener {
    public void onTestSuccess(ITestResult result) {

        System.out.println(
                "TEST PASSED: " + result.getName()
        );
    }

    @Override
    public void onTestFailure(ITestResult result) {

        System.out.println(
                "TEST FAILED: " + result.getName()
        );

        try {

            String timestamp = new SimpleDateFormat(
                    "yyyyMMdd_HHmmss"
            ).format(new Date());

            File source = ((TakesScreenshot)
                    DriverManager.getDriver())
                    .getScreenshotAs(OutputType.FILE);

            File destination = new File(
                    "screenshots/" +
                            result.getName() +
                            "_" +
                            timestamp +
                            ".png"
            );

            destination.getParentFile().mkdirs();

            Files.copy(
                    source.toPath(),
                    destination.toPath(),
                    StandardCopyOption.REPLACE_EXISTING
            );

            System.out.println(
                    "Screenshot saved: " +
                            destination.getAbsolutePath()
            );

        } catch (Exception e) {

            System.out.println(
                    "Unable to capture screenshot: " +
                            e.getMessage()
            );
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {

        System.out.println(
                "TEST SKIPPED: " + result.getName()
        );
    }
}
