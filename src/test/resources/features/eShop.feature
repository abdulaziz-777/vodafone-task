Feature: Vodafone eShop - Add Items to Cart

  Scenario: Add 3 products to the cart (2 selected + 1 searched)
    Given I launch the Vodafone eShop homepage
    When I select the first product "Samsung Galaxy S24"
    And I add it to the cart
    And I go back to home
    And I select the second product "iPhone 15"
    And I add it to the cart
    And I search for "AirPods" and add it to the cart
    Then I should see 3 items in the cart
