package Drivers;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class DriverManager {
    private static AndroidDriver driver;

    public static  AndroidDriver getDriver() throws MalformedURLException {
        if  (driver == null) {
            UiAutomator2Options options = new UiAutomator2Options()
                    .setDeviceName("RRCW906L9BM")
                    .setAutomationName("UiAutomator2")
                    //hasil CMD
                    .setAppPackage("com.sec.android.app.popupcalculator")
                    .setAppActivity("com.sec.android.app.popupcalculator.Calculator}")
                    .setNoReset(true);

            driver = new AndroidDriver(new URL("http://127.0.0.1:4723/"), options);
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        }
        return driver;
    }

    public static void closeDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
