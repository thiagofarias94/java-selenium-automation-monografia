Feature: Navigate to the Main Page

  Scenario Outline:
    Given I am on the login page
    And I fill the username with <username>
    And I fill the password with <password>
    And I click on the login button
    When I click on the order products filter
    And I select order by price
    Then I validate the first product has lower price than the last one
    Examples:
      | username        | password       |
      | "standard_user" | "secret_sauce" |