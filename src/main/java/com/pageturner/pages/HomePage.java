package com.pageturner.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Home page: menu links, heading and the Member Login popup.
 */
public class HomePage extends BasePage {

    private By heading = By.cssSelector("#page-home h1");
    private By loginButton = By.id("authBtn");
    private By loginPopup = By.id("authModal");
    private By loginEmail = By.id("authEmail");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public String getHeadingText() {
        return getText(heading);
    }

    // Example: clickMenu("#calculator")
    public void clickMenu(String hash) {
        click(By.cssSelector("header nav a[href='" + hash + "']"));
    }

    public boolean isSectionVisible(String sectionId) {
        return find(By.id(sectionId)).isDisplayed();
    }

    public void openLoginPopup() {
        click(loginButton);
        find(loginPopup);
    }

    public boolean isLoginPopupOpen() {
        return driver.findElement(loginPopup).isDisplayed();
    }

    public void closeLoginPopupWithEscape() {
        find(loginEmail).sendKeys(Keys.ESCAPE);
        wait.until(ExpectedConditions.invisibilityOfElementLocated(loginPopup));
    }
}
