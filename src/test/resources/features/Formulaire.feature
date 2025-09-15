Feature: Automation Practice Form

  @LoginFormulaire
  Scenario: Fill the form and submit
    Given the user is on the form page
    When the user fills the form with valid data
    And submits the form
    Then the form submission should be successful
    
    
  Scenario: Add a new user
    Given I open the web tables page
    When I add a new user "Aya" "Zgolli" "aya@example.com" "25" "2000" "QA"
    Then I should see user with email "aya@example.com" in the table

  Scenario: Delete a user
    Given I open the web tables page
    When I delete user with email "aya@example.com"
    Then I should see user with email "aya@example.com" in the table
    
  Scenario: Handle alert and prompt
    Given the user is on the alerts page
    When the user clicks the button "alertButton"
    Then the alert shows the text "This is an alert"

  Scenario: Enter text in prompt alert
    Given the user is on the alerts page
    When the user clicks the button "promtButton"
    And the user enters "Test input" in the prompt alert
    Then the alert shows the text "You entered Test input"

  Scenario: Switch and verify iframe content
    Given the user is on the frames page
    When the user switches to iframe "frame1"
    Then the content of iframe element "sampleHeading" is "This is Frame 1"
    When the user switches to iframe "frame2"
    Then the content of iframe element "sampleHeading" is "This is Frame 2"
    
  