Feature: Product Interactions
  I want to search for products

  Scenario: Search for a Product
    Given I navigate to Automation Exercise URL
    When I click on "Products" button
    And I search for "T-Shirt"
    Then I should see "SEARCHED PRODUCTS" header
    And I should see at least one product listed