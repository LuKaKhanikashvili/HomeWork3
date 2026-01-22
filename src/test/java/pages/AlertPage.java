package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Model for Alert Testing
 * Encapsulates all alert-related elements and interactions
 */
public class AlertPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private final By alertWithTextboxTab = By.xpath("//a[@href='#Textbox']");
    private final By alertButton = By.xpath("//button[contains(@class,'btn-info')]");
    private final By resultText = By.id("demo1");

    public AlertPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Step("Navigate to alerts page")
    public void navigateToAlertsPage() {
        driver.get("https://demo.automationtesting.in/Alerts.html");
    }

    @Step("Click on Alert with Textbox tab")
    public void clickAlertWithTextboxTab() {
        WebElement tab = wait.until(ExpectedConditions.elementToBeClickable(alertWithTextboxTab));
        tab.click();
    }

    @Step("Click on alert button")
    public void clickAlertButton() {
        WebElement button = wait.until(ExpectedConditions.elementToBeClickable(alertButton));
        button.click();
    }

    @Step("Handle prompt alert with text: {textToSend}")
    public void handlePromptAlert(String textToSend) {
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.sendKeys(textToSend);
        alert.accept();
    }

    @Step("Get result text from page")
    public String getResultText() {
        WebElement result = wait.until(ExpectedConditions.visibilityOfElementLocated(resultText));
        return result.getText();
    }

    @Step("Test alert with textbox flow: {textToSend}")
    public String testAlertWithTextbox(String textToSend) {
        clickAlertWithTextboxTab();
        clickAlertButton();
        handlePromptAlert(textToSend);
        return getResultText();
    }
}
