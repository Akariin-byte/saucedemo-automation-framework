Feature: Login Functionality

  Scenario: Success Login
    Given I am on the SauceDemo login page
    When I enter username "standard_user" and password "secret_sauce"
    Then I should see the products title "Products"

  Scenario: Failed Login with locked out user
    Given I am on the SauceDemo login page
    When I enter username "locked_out_user" and password "secret_sauce"
    Then I should see an error message containing "Sorry, this user has been locked out"