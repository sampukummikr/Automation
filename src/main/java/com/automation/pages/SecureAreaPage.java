package com.automation.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object representing the Secure Area landing page (post-login success).
 */
public class SecureAreaPage extends BasePage {

    // Locators
    private final By flashMessage = By.id("flash");
    private final By logoutButton = By.cssSelector("a.button.secondary.radius");

    /**
     * Constructor.
     *
     * @param driver active WebDriver instance
     */
    public SecureAreaPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Retrieve the text content of the success flash message.
     *
     * @return success message as string
     */
    @Step("Getting success message from secure page")
    public String getSuccessMessage() {
        return getText(flashMessage).replace("×", "").trim();
    }

    /**
     * Click the logout button.
     *
     * @return a new LoginPage instance representing the redirect
     */
    @Step("Clicking the logout button")
    public LoginPage clickLogout() {
        click(logoutButton);
        return new LoginPage(driver);
    }
}
