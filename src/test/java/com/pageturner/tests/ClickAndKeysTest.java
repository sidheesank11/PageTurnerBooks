package com.pageturner.tests;

import com.pageturner.base.BaseTest;
import com.pageturner.pages.CalculatorPage;
import com.pageturner.pages.ContactPage;
import com.pageturner.pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Click and Keys (CTRL+A, BACK_SPACE, ENTER, TAB, ESCAPE).
 */
public class ClickAndKeysTest extends BaseTest {

    @Test
    public void testClick() throws InterruptedException {
        HomePage home = new HomePage(driver);
        home.clickMenu("#calculator");

        CalculatorPage calculator = new CalculatorPage(driver);
        calculator.clickCalculate();
        Assert.assertTrue(calculator.getMonthlyCost().contains("₹"), "Cost should show the rupee symbol");

        home.openLoginPopup();
        Assert.assertTrue(home.isLoginPopupOpen(), "Login popup should open");
        Thread.sleep(1000);
    }

    @Test
    public void testKeys() throws InterruptedException {
        HomePage home = new HomePage(driver);

        // CTRL+A, BACK_SPACE and ENTER on the calculator
        home.clickMenu("#calculator");
        CalculatorPage calculator = new CalculatorPage(driver);
        String oldYearlyCost = calculator.getYearlyCost();
        calculator.replaceBooksUsingKeys("30");
        Assert.assertEquals(calculator.getBooksValue(), "30");
        calculator.pressEnterInPriceField();
        Assert.assertNotEquals(calculator.getYearlyCost(), oldYearlyCost, "ENTER should recalculate");
        Thread.sleep(800);

        // TAB moves from Name field to Email field
        home.clickMenu("#contact");
        ContactPage contact = new ContactPage(driver);
        contact.typeNameTabEmail("Asha Mehta", "asha.mehta@example.com");
        Assert.assertEquals(contact.getNameValue(), "Asha Mehta");
        Assert.assertEquals(contact.getEmailValue(), "asha.mehta@example.com");
        Thread.sleep(800);

        // ESCAPE closes the login popup
        home.openLoginPopup();
        home.closeLoginPopupWithEscape();
        Assert.assertFalse(home.isLoginPopupOpen(), "ESCAPE should close the popup");
    }
}
