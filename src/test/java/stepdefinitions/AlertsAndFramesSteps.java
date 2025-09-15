package stepdefinitions;

import io.cucumber.java.en.*;
import pages.AlertsPage;
import pages.FramesPage;

import static org.junit.Assert.assertEquals;

public class AlertsAndFramesSteps {
    AlertsPage alertsPage = new AlertsPage(hooks.getDriver());
    FramesPage framesPage = new FramesPage(hooks.getDriver());

    @When("the user clicks the button {string}")
    public void click_alert_button(String buttonId) {
        alertsPage.clickAlertButton(buttonId);
    }

    @Then("the alert shows the text {string}")
    public void verify_alert_text(String expectedText) {
        String alertText = alertsPage.getAlertText();
        assertEquals(expectedText, alertText);
        alertsPage.acceptAlert();
    }

    @When("the user enters {string} in the prompt alert")
    public void enter_text_in_prompt_alert(String text) {
        alertsPage.sendTextToAlert(text);
    }

    @When("the user switches to iframe {string}")
    public void switch_to_frame(String frameId) {
        framesPage.switchToFrame(frameId);
    }

    @Then("the content of iframe element {string} is {string}")
    public void verify_frame_content(String elementId, String expectedContent) {
        String content = framesPage.getFrameContent(elementId);
        assertEquals(expectedContent, content);
        framesPage.switchToDefaultContent();
    }

}
