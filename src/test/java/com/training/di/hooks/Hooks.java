package com.training.di.hooks;


import java.time.Duration;

import io.cucumber.java.After;
import io.cucumber.java.Before;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import com.training.di.context.TestContext;

public class Hooks {

    private final TestContext testContext;

    // PicoContainer injects the shared TestContext instance
    public Hooks(TestContext testContext) {
        this.testContext = testContext;
    }

    @Before
    public void setUp() {
        // ChromeOptions can be customized as needed (headless, incognito, etc.)
        ChromeOptions options = new ChromeOptions();

        // Selenium Manager (built-in) automatically resolves correct ChromeDriver
        WebDriver driver = new ChromeDriver(options);

        // Browser setup
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        // Store driver in shared TestContext for DI access
        testContext.setDriver(driver);
    }

    @After
    public void tearDown() {
        if (testContext != null) {
            try {
                testContext.getDriver().quit();
            } catch (Exception e) {
                // Ignore cleanup exceptions
            }
        }
    }
}