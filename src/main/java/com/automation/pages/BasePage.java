package com.automation.pages;

import com.automation.utils.ConfigReader;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * BasePage encapsulates common browser actions and explicit wait strategies,
 * acting as the superclass for all Page Objects.
 */
public class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait;

    /**
     * Constructor initializing the page driver and its explicit wait wrapper.
     *
     * @param driver active WebDriver instance
     */
    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getTimeout()));
    }

    /**
     * Find element with built-in explicit visibility wait.
     *
     * @param locator locator strategy (By)
     * @return visible WebElement
     */
    protected WebElement findElement(By locator) {
        return waitForElementToBeVisible(locator);
    }

    /**
     * Wait until element is visible in the DOM.
     *
     * @param locator locator strategy (By)
     * @return visible WebElement
     */
    protected WebElement waitForElementToBeVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    /**
     * Wait until element is clickable.
     *
     * @param locator locator strategy (By)
     * @return clickable WebElement
     */
    protected WebElement waitForElementToBeClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    /**
     * Click on an element after waiting for it to be clickable.
     *
     * @param locator locator strategy (By)
     */
    protected void click(By locator) {
        waitForElementToBeClickable(locator).click();
    }

    /**
     * Write text into a text field after clearing it.
     *
     * @param locator locator strategy (By)
     * @param text    text to write
     */
    protected void writeText(By locator, String text) {
        WebElement element = findElement(locator);
        element.clear();
        element.sendKeys(text);
    }

    /**
     * Get text content from a web element.
     *
     * @param locator locator strategy (By)
     * @return text contents of the element
     */
    protected String getText(By locator) {
        return findElement(locator).getText();
    }

    /**
     * Check if an element is currently displayed on screen.
     *
     * @param locator locator strategy (By)
     * @return true if visible, false otherwise
     */
    protected boolean isDisplayed(By locator) {
        try {
            return findElement(locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
