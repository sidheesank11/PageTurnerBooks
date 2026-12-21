package com.pageturner.tests;

import com.pageturner.base.BaseTest;
import com.pageturner.config.TestConfig;
import com.pageturner.pages.CalculatorPage;
import com.pageturner.pages.HomePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Radio buttons (on the calculator page) and checkboxes (on checkbox-demo.html).
 * The calculator has only radio buttons, so the checkbox test uses a small extra page
 * that is served by the same local demo site.
 */
public class CheckboxAndRadioTest extends BaseTest {

    @Test
    public void testRadioButtons() throws InterruptedException {
        new HomePage(driver).clickMenu("#calculator");
        CalculatorPage calculator = new CalculatorPage(driver);

        Assert.assertTrue(calculator.isPaperbackSelected(), "Paperback is selected by default");
        Assert.assertFalse(calculator.isHardcoverSelected());

        String oldCost = calculator.getMonthlyCost();
        calculator.selectHardcover();
        Assert.assertTrue(calculator.isHardcoverSelected(), "Hardcover should be selected");
        Assert.assertFalse(calculator.isPaperbackSelected(), "Paperback should be deselected");

        calculator.clickCalculate();
        Assert.assertNotEquals(calculator.getMonthlyCost(), oldCost, "Hardcover costs more");
        Thread.sleep(1000);
    }

    @Test
    public void testCheckboxes() throws InterruptedException {
        driver.get(TestConfig.getBaseUrl() + "/checkbox-demo.html");

        WebElement giftWrap = driver.findElement(By.id("chkGiftWrap"));
        WebElement express = driver.findElement(By.id("chkExpressDelivery"));
        WebElement bookmarks = driver.findElement(By.id("chkBookmarkSet"));
        WebElement signedEdition = driver.findElement(By.id("chkDisabledOption"));

        // Starting state
        Assert.assertFalse(giftWrap.isSelected());
        Assert.assertTrue(express.isSelected());
        Assert.assertFalse(signedEdition.isEnabled(), "Signed Edition should be disabled");

        // Tick two boxes and untick one
        giftWrap.click();
        bookmarks.click();
        express.click();
        Thread.sleep(1000);

        Assert.assertTrue(giftWrap.isSelected());
        Assert.assertTrue(bookmarks.isSelected());
        Assert.assertFalse(express.isSelected());
        Assert.assertEquals(driver.findElement(By.id("summary")).getText(), "Selected: Gift Wrap, Bookmark Set");
    }
}
