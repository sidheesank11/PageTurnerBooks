package com.pageturner.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

/**
 * Free 7-Day Reader Pass form.
 */
public class ContactPage extends BasePage {

    private By nameField = By.id("name");
    private By emailField = By.id("email");
    private By phoneField = By.id("phone");
    private By submitButton = By.cssSelector("#contactForm button[type='submit']");
    private By successMessage = By.id("formSuccess");

    public ContactPage(WebDriver driver) {
        super(driver);
    }

    public void enterName(String name) {
        type(nameField, name);
    }

    public void enterEmail(String email) {
        type(emailField, email);
    }

    public void enterPhone(String phone) {
        type(phoneField, phone);
    }

    // Type the name, press TAB to move to the next field, then type the email
    public void typeNameTabEmail(String name, String email) {
        find(nameField).sendKeys(name, Keys.TAB, email);
    }

    public String getNameValue() {
        return getValue(nameField);
    }

    public String getEmailValue() {
        return getValue(emailField);
    }

    public boolean isSubmitEnabled() {
        return find(submitButton).isEnabled();
    }

    public void clickSubmit() {
        click(submitButton);
    }

    public String getSuccessMessage() {
        return getText(successMessage);
    }
}
