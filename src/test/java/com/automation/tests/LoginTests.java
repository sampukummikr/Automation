package com.automation.tests;

import com.automation.pages.LoginPage;
import com.automation.pages.SecureAreaPage;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Test class containing positive and negative test cases for the Login page.
 */
@Feature("Authentication")
public class LoginTests extends BaseTest {

    @Test(priority = 1, description = "Verify successful login with valid credentials")
    @Story("Valid Credentials Login")
    @Description("Test Case: Enter correct username and password, verify redirection to secure area, and validate the success banner.")
    @Severity(SeverityLevel.BLOCKER)
    public void testSuccessfulLogin() {
        LoginPage loginPage = new LoginPage(driver);
        
        // Log in using standard credentials
        loginPage.login("tomsmith", "SuperSecretPassword!");
        
        // Instantiate the Secure Area Page (landing page post-login)
        SecureAreaPage secureAreaPage = new SecureAreaPage(driver);
        
        // Retrieve and assert the success flash message
        String actualMessage = secureAreaPage.getSuccessMessage();
        String expectedMessage = "You logged into a secure area!";
        
        Assert.assertTrue(actualMessage.contains(expectedMessage), 
                "Success banner did not contain expected text! Actual: " + actualMessage);
                
        // Perform logout and verify user is redirected back to login page
        LoginPage redirectedPage = secureAreaPage.clickLogout();
        Assert.assertTrue(redirectedPage.isErrorMessageDisplayed(), "Should display logout redirection banner.");
        Assert.assertTrue(redirectedPage.getErrorMessage().contains("You logged out of the secure area!"),
                "Logout banner did not match expected! Actual: " + redirectedPage.getErrorMessage());
    }

    @Test(priority = 2, description = "Verify failed login with invalid credentials")
    @Story("Invalid Credentials Login")
    @Description("Test Case: Enter incorrect username and password, click login, and assert the validation error banner is displayed.")
    @Severity(SeverityLevel.CRITICAL)
    public void testUnsuccessfulLogin() {
        LoginPage loginPage = new LoginPage(driver);
        
        // Log in using incorrect credentials
        loginPage.login("invalidUser", "invalidPassword");
        
        // Assert that the error banner is displayed
        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), "Validation error banner was not displayed!");
        
        // Retrieve and assert the error flash message
        String actualMessage = loginPage.getErrorMessage();
        String expectedMessage = "Your username is invalid!";
        
        Assert.assertTrue(actualMessage.contains(expectedMessage), 
                "Error banner did not contain expected text! Actual: " + actualMessage);
    }
}
