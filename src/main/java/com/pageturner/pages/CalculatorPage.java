package com.pageturner.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

/**
 * Reading Budget Calculator page.
 */
public class CalculatorPage extends BasePage {

    private By paperback = By.cssSelector("input[name='calcFormat'][value='paperback']");
    private By hardcover = By.cssSelector("input[name='calcFormat'][value='hardcover']");
    private By booksField = By.id("calcBooks");
    private By priceField = By.id("calcPrice");
    private By calculateButton = By.cssSelector("#bookBudgetForm button[type='submit']");
    private By monthlyCost = By.id("resMonthlyCost");
    private By yearlyCost = By.id("resYearlyCost");

    public CalculatorPage(WebDriver driver) {
        super(driver);
    }

    public boolean isPaperbackSelected() {
        return driver.findElement(paperback).isSelected();
    }

    public boolean isHardcoverSelected() {
        return driver.findElement(hardcover).isSelected();
    }

    public void selectHardcover() {
        click(hardcover);
    }

    // CTRL+A selects the old text, BACK_SPACE deletes it, then the new value is typed
    public void replaceBooksUsingKeys(String books) {
        find(booksField).sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.BACK_SPACE, books);
    }

    public String getBooksValue() {
        return getValue(booksField);
    }

    public void clickCalculate() {
        click(calculateButton);
    }

    public void pressEnterInPriceField() {
        find(priceField).sendKeys(Keys.ENTER);
    }

    public String getMonthlyCost() {
        return getText(monthlyCost);
    }

    public String getYearlyCost() {
        return getText(yearlyCost);
    }
}
