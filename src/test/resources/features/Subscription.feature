Feature: Subscription Functionality
  I want to subscribe to the newsletter

  Scenario: Verify Subscription in home page
    Given I navigate to Automation Exercise URL
    When I scroll down to the footer
    And I enter email "testuser@test.com" in subscription input
    And I click the arrow button
    Then I should see the success message "You have been successfully subscribed!"