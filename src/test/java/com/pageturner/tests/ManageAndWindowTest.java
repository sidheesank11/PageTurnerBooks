package com.pageturner.tests;

import com.pageturner.base.BaseTest;
import com.pageturner.config.TestConfig;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Point;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

/**
 * manage() for timeouts and cookies, and window() for size, position and tabs.
 */
public class ManageAndWindowTest extends BaseTest {

    @Test
    public void testTimeoutsAndCookies() throws InterruptedException {
        // Timeouts
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(7));
        Assert.assertEquals(driver.manage().timeouts().getImplicitWaitTimeout(), Duration.ofSeconds(7));

        // Cookies: add, read, delete
        driver.manage().addCookie(new Cookie("pageturner_test", "active"));
        Cookie cookie = driver.manage().getCookieNamed("pageturner_test");
        Assert.assertNotNull(cookie, "Cookie should exist");
        Assert.assertEquals(cookie.getValue(), "active");

        driver.manage().deleteCookieNamed("pageturner_test");
        Assert.assertNull(driver.manage().getCookieNamed("pageturner_test"), "Cookie should be deleted");
    }

    @Test
    public void testWindowAndTabs() throws InterruptedException {
        // Size
        driver.manage().window().setSize(new Dimension(1200, 800));
        Thread.sleep(800);
        Assert.assertTrue(driver.manage().window().getSize().getWidth() > 0);

        // Position
        driver.manage().window().setPosition(new Point(30, 30));
        Assert.assertNotNull(driver.manage().window().getPosition());

        // Maximize
        driver.manage().window().maximize();
        Thread.sleep(1500);

        // Open a new tab with JavaScript, wait until 2 tabs exist, then switch to the new one
        String firstTab = driver.getWindowHandle();
        ((JavascriptExecutor) driver).executeScript("window.open('about:blank', '_blank');");
        new WebDriverWait(driver, Duration.ofSeconds(20)).until(ExpectedConditions.numberOfWindowsToBe(2));
        Assert.assertEquals(driver.getWindowHandles().size(), 2, "Two tabs should be open");

        for (String handle : driver.getWindowHandles()) {
            if (!handle.equals(firstTab)) {
                driver.switchTo().window(handle);
            }
        }

        driver.get(TestConfig.getBaseUrl() + "/#pricing");
        Assert.assertTrue(driver.getCurrentUrl().contains("#pricing"));
        Thread.sleep(1000);

        // Close the new tab and go back to the first tab
        driver.close();
        driver.switchTo().window(firstTab);
        Assert.assertEquals(driver.getWindowHandles().size(), 1, "Only one tab should remain");
        Assert.assertTrue(driver.getTitle().contains("PageTurner Books"));
    }
}
