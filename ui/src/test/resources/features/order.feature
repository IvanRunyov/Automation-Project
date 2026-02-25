@ui

  Feature: UI Scenario

    Background:
      Given The user is on Home Screen

      Scenario: Verify successful purchase
        When The user add product in the shopping card
        And Navigate to the Checkout page
        And Fill all mandatory information
        Then Click on Pay now button