Feature: Navigate to the Main Page

  Scenario:
    Given I am on the main page
    When I fill the search bar with "test automation"
    And I click on the search button
    Then I check the result list