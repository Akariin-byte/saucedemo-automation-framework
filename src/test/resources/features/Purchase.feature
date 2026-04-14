Feature: Purchase Functionality

  Scenario: Success Purchase
    Given I am on the SauceDemo login page
    When I enter username "standard_user" and password "secret_sauce"
    Then I should see the products title "Products"
    Then I click the product sort container and select "Price (low to high)"

