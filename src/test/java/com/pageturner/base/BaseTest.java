package com.pageturner.base;

import com.pageturner.config.TestConfig;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

/**
 * Opens Chrome on the PageTurner Books site before each test and closes it after.
 * Tip: run with  -Dheadless=true  to run without a visible browser window (most stable).
 */
public class BaseTest {

    protected WebDriver driver;

    @BeforeMethod
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");

        // These switches stop Chrome on Windows from freezing or closing when
        // another window (like Eclipse) covers it.
        options.addArguments("--disable-features=CalculateNativeWinOcclusion");
        options.addArguments("--disable-backgrounding-occluded-windows");
        options.addArguments("--disable-renderer-backgrounding");
        options.addArguments("--disable-background-timer-throttling");
        options.addArguments("--disable-extensions");
        options.addArguments("--no-first-run");
        options.addArguments("--no-default-browser-check");

        if (Boolean.getBoolean("headless")) {
            options.addArguments("--headless=new", "--window-size=1366,900");
        }

        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(TestConfig.IMPLICIT_WAIT_SECONDS));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(TestConfig.PAGE_LOAD_TIMEOUT_SECONDS));
        driver.manage().window().maximize();
        driver.get(TestConfig.getBaseUrl());
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        try {
            if (driver != null) {
                driver.quit();
            }
        } catch (Exception e) {
            // browser was already closed - nothing more to do
        }
    }
}
