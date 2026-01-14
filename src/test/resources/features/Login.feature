Feature: Login functionality

  @Test
  Scenario: Login with valid credentials
    Given User is on the login page
    When User enters valid email ID "standard_user" into email field
    And User enters valid password "secret_sauce" into password field
    And User click on login button
    Then User should be logged in successfully

  @Test
  Scenario: Login with locked out credentials
    Given User is on the login page
    When User enters invalid email ID "locked_out_user" into email field
    And User enters invalid password "secret_sauce" into password field
    And User click on login button
    Then User should see an error message

  Scenario: login with valid email and invalid password
    Given User is on the login page
    When User enters valid email ID "amotooricap9@gmail.com" into email field
    And User enters invalid password "wrongpassword" into password field
    And User click on login button
    Then User should see an error message

  Scenario: Login with invalid email and valid password
    Given User is on the login page
    When User enters invalid email ID "abc@gmail.com" into email field
    And User enters valid password "12345" into password field
    And User click on login button
    Then User should see an error message

  Scenario: Login without providing any credentials
    Given User is on the login page
    When User leaves email field empty
    And User leaves password field empty
    And User click on login button
    Then User should see an error message