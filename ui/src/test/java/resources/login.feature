@ui
Feature: UI Scenario

  Background:
    Given the user navigate to the Login page

    Scenario: User logs into Sauce labs
      When the user enter valid username
      And the user enter valid password
      And the user click on the login button
      Then the user should see page header value is 'Products'

  Scenario: User purchase item
    Given the user is logged in
    When the user add Backpack to his cart
    Then the user should see page header value is 'Products'

  Scenario: User logs in Inbet
    Given the user is logged in
    When the popup is intercepted