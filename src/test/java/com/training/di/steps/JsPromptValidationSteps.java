package com.training.di.steps;



import io.cucumber.java.en.Then;
import org.testng.Assert;

import com.training.di.context.ContextKeys;
import com.training.di.context.TestContext;
import com.training.di.pages.JsAlertsPage;

public class JsPromptValidationSteps {

    private final TestContext testContext;
    private final JsAlertsPage jsAlertsPage;

    public JsPromptValidationSteps(TestContext testContext) {
        this.testContext = testContext;
        this.jsAlertsPage = testContext
                .getPageObjectManager()
                .getJsAlertsPage();
    }

    @Then("I should see the same text in the result message")
    public void i_should_see_the_same_text_in_the_result_message() {

        // Retrieve the SAME text stored earlier by JsPromptActionSteps
        String enteredText = (String) testContext
                .getScenarioContext()
                .get(ContextKeys.PROMPT_INPUT_TEXT);

        // Expected output format shown on UI
        String expectedResult = "You entered: " + enteredText;

        // Actual text from the page
        String actualResult = jsAlertsPage.getResultText();

        // Assert validation
        Assert.assertEquals(
                actualResult,
                expectedResult,
                "Prompt result message does not match the stored Scenario Context value."
        );
    }
}