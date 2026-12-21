package com.pageturner.tests;

import com.pageturner.base.BaseTest;
import com.pageturner.config.TestConfig;
import com.pageturner.pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Navigation: to(), back(), forward(), refresh().
 */
public class NavigationTest extends BaseTest {

    @Test
    public void testNavigation() throws InterruptedException {
        HomePage home = new HomePage(driver);
        String url = TestConfig.getBaseUrl();

        driver.navigate().to(url + "/#about");
        Assert.assertTrue(home.isSectionVisible("page-about"), "About page should be visible");
        Thread.sleep(800);

        driver.navigate().to(url + "/#calculator");
        Assert.assertTrue(home.isSectionVisible("page-calculator"), "Calculator page should be visible");
        Thread.sleep(800);

        driver.navigate().back();
        Assert.assertTrue(home.isSectionVisible("page-about"), "Back should open About page");
        Thread.sleep(800);

        driver.navigate().forward();
        Assert.assertTrue(home.isSectionVisible("page-calculator"), "Forward should open Calculator page");
        Thread.sleep(800);

        driver.navigate().refresh();
        Assert.assertTrue(home.isSectionVisible("page-calculator"), "Calculator page should stay after refresh");
    }
}
