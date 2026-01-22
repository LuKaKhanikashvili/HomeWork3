package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Model for DemoQA Automation Practice Form
 * Encapsulates all form-related elements and interactions
 */
public class FormPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private final By firstNameField = By.id("firstName");
    private final By lastNameField = By.id("lastName");
    private final By emailField = By.id("userEmail");
    private final By genderMaleLabel = By.xpath("//label[@for='gender-radio-1']");
    private final By mobileField = By.id("userNumber");
    private final By dateOfBirthInput = By.id("dateOfBirthInput");
    private final By monthSelect = By.className("react-datepicker__month-select");
    private final By yearSelect = By.className("react-datepicker__year-select");
    private final By subjectsInput = By.id("subjectsInput");
    private final By hobbySportsLabel = By.xpath("//label[@for='hobbies-checkbox-1']");
    private final By currentAddressField = By.id("currentAddress");
    private final By stateDropdown = By.id("state");
    private final By cityDropdown = By.id("city");
    private final By submitButton = By.id("submit");
    private final By modalContent = By.className("modal-content");

    public FormPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Step("Navigate to form page")
    public void navigateToFormPage() {
        driver.get("https://demoqa.com/automation-practice-form");
    }

    @Step("Fill first name: {firstName}")
    public void fillFirstName(String firstName) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameField));
        element.sendKeys(firstName);
    }

    @Step("Fill last name: {lastName}")
    public void fillLastName(String lastName) {
        WebElement element = driver.findElement(lastNameField);
        element.sendKeys(lastName);
    }

    @Step("Fill email: {email}")
    public void fillEmail(String email) {
        WebElement element = driver.findElement(emailField);
        element.sendKeys(email);
    }

    @Step("Select gender - Male")
    public void selectGenderMale() {
        WebElement genderElement = driver.findElement(genderMaleLabel);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", genderElement);
    }

    @Step("Fill mobile number: {mobile}")
    public void fillMobile(String mobile) {
        WebElement element = driver.findElement(mobileField);
        element.sendKeys(mobile);
    }

    @Step("Select date of birth: month={month}, year={year}, day={day}")
    public void selectDateOfBirth(String month, String year, String day) {
        WebElement dateInput = driver.findElement(dateOfBirthInput);
        dateInput.click();
        
        WebElement monthSelectElement = wait.until(ExpectedConditions.elementToBeClickable(monthSelect));
        monthSelectElement.click();
        WebElement monthOption = driver.findElement(By.xpath("//option[@value='" + month + "']"));
        monthOption.click();

        WebElement yearSelectElement = driver.findElement(yearSelect);
        yearSelectElement.click();
        WebElement yearOption = driver.findElement(By.xpath("//option[@value='" + year + "']"));
        yearOption.click();

        WebElement dayOption = driver.findElement(
                By.xpath("//div[contains(@class,'react-datepicker__day') and text()='" + day + "']"));
        dayOption.click();
    }

    @Step("Select subject: {subject}")
    public void selectSubject(String subject) {
        WebElement subjectElement = driver.findElement(subjectsInput);
        subjectElement.sendKeys(subject);
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[contains(@class,'subjects-auto-complete__option') and text()='" + subject + "']")))
                .click();
    }

    @Step("Select hobby - Sports")
    public void selectHobbySports() {
        WebElement hobbyElement = driver.findElement(hobbySportsLabel);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", hobbyElement);
    }

    @Step("Fill current address: {address}")
    public void fillCurrentAddress(String address) {
        WebElement addressElement = driver.findElement(currentAddressField);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", addressElement);
        addressElement.sendKeys(address);
    }

    @Step("Select state: {state}")
    public void selectState(String state) {
        WebElement stateElement = driver.findElement(stateDropdown);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", stateElement);
        stateElement.click();
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[contains(@class,'option') and text()='" + state + "']"))).click();
    }

    @Step("Select city: {city}")
    public void selectCity(String city) {
        WebElement cityElement = driver.findElement(cityDropdown);
        cityElement.click();
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[contains(@class,'option') and text()='" + city + "']"))).click();
    }

    @Step("Submit form")
    public void submitForm() {
        WebElement submitElement = driver.findElement(submitButton);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", submitElement);
    }

    @Step("Get modal content text")
    public String getModalContent() {
        WebElement modal = wait.until(ExpectedConditions.visibilityOfElementLocated(modalContent));
        return modal.getText();
    }
}
