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
import pages.FormPage;

/**
 * Test class for DemoQA Form Testing
 * Uses Page Object Model pattern
 * Includes Allure reporting annotations
 */
@Epic("DemoQA Form Tests")
@Feature("Form Submission")
public class FormTests extends BaseTest {

    @Test(description = "Test form submission with valid data")
    @Story("User submits form with all required fields")
    @Severity(SeverityLevel.CRITICAL)
    @Description("This test validates that a user can successfully submit the automation practice form " +
            "with all required fields filled correctly and the success modal is displayed")
    @TmsLink("DEMOQA-001")
    public void testFormSubmission() {
        FormPage formPage = new FormPage(driver);
        
        // Navigate to form
        formPage.navigateToFormPage();
        
        // Fill form fields
        formPage.fillFirstName("Luka");
        formPage.fillLastName("Khanikashvili");
        formPage.fillEmail("22100525@ibsu.edu.ge");
        formPage.selectGenderMale();
        formPage.fillMobile("1234567890");
        
        // Select date of birth (month 5 = June, year 1990, day 15)
        formPage.selectDateOfBirth("5", "1990", "15");
        
        // Select subject
        formPage.selectSubject("Maths");
        
        // Select hobby
        formPage.selectHobbySports();
        
        // Fill address
        formPage.fillCurrentAddress("123 Main Street, New York");
        
        // Select state and city
        formPage.selectState("NCR");
        formPage.selectCity("Delhi");
        
        // Submit form
        formPage.submitForm();
        
        // Get modal content and verify
        String modalText = formPage.getModalContent();
        
        // Assertions
        Assert.assertTrue(modalText.contains("Luka Khanikashvili"), 
                "Student Name should contain 'Luka Khanikashvili'");
        Assert.assertTrue(modalText.contains("22100525@ibsu.edu.ge"), 
                "Email should be '22100525@ibsu.edu.ge'");
        Assert.assertTrue(modalText.contains("Male"), 
                "Gender should be 'Male'");
        Assert.assertTrue(modalText.contains("1234567890"), 
                "Mobile should be '1234567890'");
        Assert.assertTrue(modalText.contains("Maths"), 
                "Subject should include 'Maths'");
        Assert.assertTrue(modalText.contains("Sports"), 
                "Hobbies should include 'Sports'");

        System.out.println("✓ Form submission test passed successfully!");
    }

    @Test(description = "Test form submission with different data")
    @Story("User submits form with alternative data set")
    @Severity(SeverityLevel.HIGH)
    @Description("This test validates form submission with alternative test data")
    public void testFormSubmissionAlternative() {
        FormPage formPage = new FormPage(driver);
        
        formPage.navigateToFormPage();
        
        formPage.fillFirstName("John");
        formPage.fillLastName("Doe");
        formPage.fillEmail("john.doe@example.com");
        formPage.selectGenderMale();
        formPage.fillMobile("9876543210");
        formPage.selectDateOfBirth("0", "2000", "20");
        formPage.selectSubject("Maths");
        formPage.selectHobbySports();
        formPage.fillCurrentAddress("456 Oak Avenue, Los Angeles");
        formPage.selectState("NCR");
        formPage.selectCity("Delhi");
        formPage.submitForm();
        
        String modalText = formPage.getModalContent();
        
        Assert.assertTrue(modalText.contains("John Doe"), 
                "Student Name should contain 'John Doe'");
        Assert.assertTrue(modalText.contains("john.doe@example.com"), 
                "Email should be 'john.doe@example.com'");

        System.out.println("✓ Alternative form submission test passed successfully!");
    }
}
