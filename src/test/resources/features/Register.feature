Feature: User Registration
  I want to register new users using external data.

  @DataDriven
  Scenario Outline: Register a user with Excel Data
    Given I navigate to Automation Exercise URL
    When I perform initial signup with name "<name>" and email "<email>"
    And I fill the registration form using data from Excel row <row_index>
    And I click Create Account button
    Then I should see the Account Created message

    Examples:
      | name      | email                   | row_index |
      | Student1  | student123@test.com     | 1         |
      | Student2  | student456@test.com     | 2         |