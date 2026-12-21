package com.pageturner.pages;

import com.pageturner.config.TestConfig;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Common helper methods used by every page class.
 */
public class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(TestConfig.EXPLICIT_WAIT_SECONDS));
    }

    // Wait until the element is visible and return it
    protected WebElement find(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    // Scroll to the element, wait until it can be clicked, then click
    protected void click(By locator) {
        WebElement element = find(locator);
        scrollTo(element);
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    // Clear the field and type new text
    protected void type(By locator, String text) {
        WebElement element = find(locator);
        scrollTo(element);
        element.clear();
        element.sendKeys(text);
    }

    protected String getText(By locator) {
        return find(locator).getText().trim();
    }

    protected String getValue(By locator) {
        return find(locator).getAttribute("value");
    }

    protected void scrollTo(WebElement element) {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});", element);
    }
}
