@api
Feature: API Scenario

    Scenario: User is created
      When post request is executed via Create User endpoint
      Then the created user is valid