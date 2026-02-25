package com.training.di.context;

import org.openqa.selenium.WebDriver;

import com.training.di.managers.PageObjectManager;

public class TestContext {

    private WebDriver driver;
    private final ScenarioContext scenarioContext;
    private PageObjectManager pageObjectManager;

    // PicoContainer creates ONE instance per scenario
    // and injects it into all step definition classes.
    public TestContext() {
        this.scenarioContext = new ScenarioContext();
    }

    // Getter for WebDriver
    public WebDriver getDriver() {
        if (driver == null) {
            throw new IllegalStateException(
                    "Driver is not initialized. Check Hooks @Before."
            );
        }
        return driver;
    }

    // Setter for WebDriver
    public void setDriver(WebDriver driver) {
        this.driver = driver;

        // Initialize PageObjectManager when driver becomes available
        this.pageObjectManager = new PageObjectManager(driver);
    }

    // Getter for ScenarioContext
    public ScenarioContext getScenarioContext() {
        return scenarioContext;
    }

    // Getter for PageObjectManager
    public PageObjectManager getPageObjectManager() {
        if (pageObjectManager == null) {
            throw new IllegalStateException(
                    "PageObjectManager is not initialized. Driver may be null."
            );
        }
        return pageObjectManager;
    }
}