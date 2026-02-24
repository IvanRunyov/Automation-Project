@ui
Feature: Handle tabs

  Background:
    Given the user navigate to the Login page

    Scenario: User open a new tab
      When the user click on the click here button
      Then a new tab should be open
