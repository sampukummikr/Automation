package com.automation.tests;

import com.automation.driver.DriverManager;
import com.automation.utils.ConfigReader;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

/**
 * BaseTest manages the setup and teardown lifecycle of the WebDriver.
 * All test classes should extend BaseTest.
 */
public class BaseTest {

    protected WebDriver driver;

    /**
     * Set up the WebDriver session before each test method execution.
     * Loads configurations and navigates to the base URL.
     */
    @BeforeMethod
    public void setUp() {
        // Read global configs
        String browser = ConfigReader.getBrowser();
        boolean headless = ConfigReader.getHeadless();
        String baseUrl = ConfigReader.getBaseUrl();

        // Initialize webdriver and cache it locally in the test class for convenience
        driver = DriverManager.initializeDriver(browser, headless);
        
        // Navigate to the target website
        driver.get(baseUrl);
    }

    /**
     * Clean up the WebDriver session after each test method execution.
     */
    @AfterMethod
    public void tearDown() {
        // Quit driver and remove thread local reference
        DriverManager.quitDriver();
    }
}
