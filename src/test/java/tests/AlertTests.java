package tests;

import base.BaseTest;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import io.qameta.allure.TmsLink;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AlertPage;

/**
 * Test class for Alert Testing
 * Uses Page Object Model pattern
 * Includes Allure reporting annotations
 */
@Epic("Alert Tests")
@Feature("Prompt Alert Handling")
public class AlertTests extends BaseTest {

    @Test(description = "Test handling prompt alert with textbox")
    @Story("User interacts with prompt alert and provides text input")
    @Severity(SeverityLevel.CRITICAL)
    @Description("This test validates that a user can successfully handle a prompt alert, " +
            "input text, and verify the result is displayed correctly on the page")
    @TmsLink("ALERTS-001")
    public void testAlertWithTextbox() {
        AlertPage alertPage = new AlertPage(driver);
        
        // Navigate to alerts page
        alertPage.navigateToAlertsPage();
        
        // Test alert with textbox
        String nameToSend = "Luka Khanikashvili";
        String resultText = alertPage.testAlertWithTextbox(nameToSend);
        
        // Verify result
        Assert.assertTrue(resultText.contains(nameToSend), 
                "Result text should contain the name: " + nameToSend + ", but got: " + resultText);
        
        System.out.println("✓ Alert test passed successfully!");
        System.out.println("✓ Result text: " + resultText);
    }

    @Test(description = "Test alert with different input text")
    @Story("User submits different text to prompt alert")
    @Severity(SeverityLevel.HIGH)
    @Description("This test validates prompt alert handling with alternative input data")
    public void testAlertWithTextboxAlternative() {
        AlertPage alertPage = new AlertPage(driver);
        
        alertPage.navigateToAlertsPage();
        
        String nameToSend = "John Smith";
        String resultText = alertPage.testAlertWithTextbox(nameToSend);
        
        Assert.assertTrue(resultText.contains(nameToSend), 
                "Result text should contain the name: " + nameToSend);
        
        System.out.println("✓ Alternative alert test passed successfully!");
        System.out.println("✓ Result text: " + resultText);
    }

    @Test(description = "Test alert with special characters")
    @Story("User submits text with special characters to prompt alert")
    @Severity(SeverityLevel.MEDIUM)
    @Description("This test validates prompt alert handling with special characters in input")
    public void testAlertWithSpecialCharacters() {
        AlertPage alertPage = new AlertPage(driver);
        
        alertPage.navigateToAlertsPage();
        
        String nameToSend = "Test User 123!@#";
        String resultText = alertPage.testAlertWithTextbox(nameToSend);
        
        Assert.assertNotNull(resultText, "Result text should not be null");
        Assert.assertFalse(resultText.isEmpty(), "Result text should not be empty");
        
        System.out.println("✓ Special characters alert test passed successfully!");
        System.out.println("✓ Result text: " + resultText);
    }
}
