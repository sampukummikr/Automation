package com.automation.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object representing the Login Page of Herokuapp.
 */
public class LoginPage extends BasePage {

    // Locators
    private final By usernameField = By.id("username");
    private final By passwordField = By.id("password");
    private final By loginButton = By.cssSelector("button[type='submit']");
    private final By flashMessage = By.id("flash");

    /**
     * Constructor.
     *
     * @param driver active WebDriver instance
     */
    public LoginPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Set the username field.
     *
     * @param username username string
     * @return current LoginPage instance (Fluent interface)
     */
    @Step("Entering username: {username}")
    public LoginPage enterUsername(String username) {
        writeText(usernameField, username);
        return this;
    }

    /**
     * Set the password field.
     *
     * @param password password string
     * @return current LoginPage instance (Fluent interface)
     */
    @Step("Entering password")
    public LoginPage enterPassword(String password) {
        writeText(passwordField, password);
        return this;
    }

    /**
     * Click the Submit Login Button.
     *
     * @return new SecureAreaPage Page Object on successful redirect, or current LoginPage if unsuccessful
     */
    @Step("Clicking the login button")
    public void clickLogin() {
        click(loginButton);
    }

    /**
     * Perform complete Login action.
     *
     * @param username valid/invalid username
     * @param password valid/invalid password
     */
    @Step("Logging in with username: {username}")
    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }

    /**
     * Retrieve the text content of the error flash message banner.
     *
     * @return error message as string
     */
    @Step("Getting the error message from the flash banner")
    public String getErrorMessage() {
        return getText(flashMessage).replace("×", "").trim();
    }

    /**
     * Check if the error message banner is displayed.
     *
     * @return true if displayed, false otherwise
     */
    @Step("Checking if error message banner is visible")
    public boolean isErrorMessageDisplayed() {
        return isDisplayed(flashMessage);
    }
}
