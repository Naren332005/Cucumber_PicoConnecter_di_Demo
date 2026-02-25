package com.training.di.pages;


import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class JsAlertsPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // Page URL (The Internet app)
    private static final String PAGE_URL =
            "https://the-internet.herokuapp.com/javascript_alerts";

    // Locators
    private final By jsPromptButton = By.xpath("//button[text()='Click for JS Prompt']");
    private final By resultMessage  = By.id("result");

    public JsAlertsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Navigate to the JS Alerts page
    public void open() {
        driver.get(PAGE_URL);
    }

    // Click the "JS Prompt" button
    public void clickJsPromptButton() {
        wait.until(ExpectedConditions.elementToBeClickable(jsPromptButton)).click();
    }

    // Enter text into the JS Prompt and click OK
    public void enterTextInPromptAndAccept(String text) {
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.sendKeys(text);
        alert.accept();
    }

    // Read result message from page
    public String getResultText() {
        WebElement result =
                wait.until(ExpectedConditions.visibilityOfElementLocated(resultMessage));

        return result.getText().trim();
    }
}