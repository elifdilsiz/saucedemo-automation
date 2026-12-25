package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.Map;

public class Driver {
    private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();
    public static WebDriver getDriver(){
        if (driver.get() == null){
            ChromeOptions options = new ChromeOptions();
            options.setExperimentalOption("prefs", Map.of("profile.password_manager_leak_detection", false));
            if (ConfigReader.get("headless").equals("true")) {
                options.addArguments("--headless=new");
            }
            driver.set(new ChromeDriver(options));

        }
        return driver.get();
    }
    public static void closeDriver() {
        if (driver.get() != null) {
            driver.get().quit();
            driver.remove();
        }
    }
}
