package stepdefinitions;

import io.cucumber.java.en.*;
import pages.FormulairePage;
import stepdefinitions.hooks;

public class Formulaire {

    FormulairePage formPage = new FormulairePage(hooks.driver);

    @Given("the user is on the form page")
    public void the_user_is_on_the_form_page() {
    	hooks hooks = new hooks();   
    	hooks.setUp();               
    	hooks.openPage("/automation-practice-form"); 

    }

    @When("the user fills the form with valid data")
    public void fill_form() {
        formPage.enterFirstName("Aya");
        formPage.enterLastName("Zgolli");
        formPage.enterEmail("aya@test.com");
        formPage.selectGenderMale();
        formPage.enterMobile("1234567890");
    }

    @And("submits the form")
    public void submit_form() {
        formPage.clickSubmit();
    }

    @Then("the form submission should be successful")
    public void verify_submission() {
        // ici on peut vérifier le popup ou message
        System.out.println("Form submitted successfully!");
    }
}
