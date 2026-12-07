package com.wipro.poc.driver;

import com.wipro.poc.config.ConfigReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

/** Creates the WebDriver. Selenium Manager (built into Selenium 4.6+) fetches the driver binary. */
public final class DriverFactory {
    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    private DriverFactory() {}

    public static WebDriver init() {
        String browser = ConfigReader.get("browser").toLowerCase();
        boolean headless = ConfigReader.getBool("headless");
        WebDriver driver;

        if (browser.equals("edge")) {
            EdgeOptions o = new EdgeOptions();
            if (headless) o.addArguments("--headless=new");
            o.addArguments("--window-size=1920,1080");
            driver = new EdgeDriver(o);
        } else {
            ChromeOptions o = new ChromeOptions();
            if (headless) o.addArguments("--headless=new");
            o.addArguments("--window-size=1920,1080", "--disable-notifications");
            driver = new ChromeDriver(o);
        }
        driver.manage().window().maximize();
        DRIVER.set(driver);
        return driver;
    }

    public static WebDriver get() {
        return DRIVER.get();
    }

    public static void quit() {
        if (DRIVER.get() != null) {
            DRIVER.get().quit();
            DRIVER.remove();
        }
    }
}
