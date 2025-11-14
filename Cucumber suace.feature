Feature: user To Test Login Feature

  Scenario: user To Test Login Feature with Valid Credentials
    Given user on Login Page
    When user Username
    And user Enter Password
    And user Click on Login Button
    And user click on product image
    And user click on add to card button
    And user click on back to product
    And user click on checkbox
    And user click on checkout button
    And user enter first name
    And user enter last namwe
    And user enter postal code
    And user click on continue button
    And user click on finish button
    And user click on menu button
    And user click on logout button
    Then user should logout successfully completed
