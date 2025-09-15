package stepdefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;

import pages.FormulairePage;
import pages.WebTablesPage;
import stepdefinitions.Formulaire;

public class WebTablesSteps {
    
    WebTablesPage tablePage = new WebTablesPage(hooks.driver);

    @Given("I open the web tables page")
  
    public void the_user_is_on_the_form_page() {
    	hooks hooks = new hooks();   
    	hooks.setUp();               
    	hooks.openPage("/webtables"); 

    }

    @When("I add a new user {string} {string} {string} {string} {string} {string}")
    public void i_add_new_user(String firstName, String lastName, String email, String age, String salary, String department) {
        tablePage.clickAddButton();
        tablePage.fillForm(firstName, lastName, email, age, salary, department);
    }

    @When("I edit user with email {string}")
    public void i_edit_user(String email) {
        tablePage.editUser(email);
        // ajouter les modifications si nécessaire
    }

    @When("I delete user with email {string}")
    public void i_delete_user(String email) {
        tablePage.deleteUser(email);
    }

    @Then("I should see user with email {string} in the table")
    public void i_should_see_user(String email) {
        assert tablePage.isUserPresent(email);
    }
}
