@api
Feature: Pet API Scenario

    Scenario: Pet is created
      When post request is executed via Create Pet endpoint
      Then the created pet is valid