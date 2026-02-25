package com.training.di.managers;


import org.openqa.selenium.WebDriver;

import com.training.di.pages.JsAlertsPage;

public class PageObjectManager {

    private final WebDriver driver;
    private JsAlertsPage jsAlertsPage;

    public PageObjectManager(WebDriver driver) {
        this.driver = driver;
    }

    public JsAlertsPage getJsAlertsPage() {
        if (jsAlertsPage == null) {
            jsAlertsPage = new JsAlertsPage(driver);
        }
        return jsAlertsPage;
    }
}