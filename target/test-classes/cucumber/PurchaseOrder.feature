@Regression
Feature: Purchase the Order from Ecommerce website
  I want to use this template for my feature file

  Background:
    Given user is on the Landing Page of Ecommerce website

  Scenario Outline: Positive Test for Submitting the Order
    Given Login with username <name> and password <password>
    When user adds product1 <productName1> and product2 <productName2> to cart
    And user Checksout to the Cart page and verifies the added products in cartpage
    And user selects country <country> on order page and Submits order
    Then "THANKYOU FOR THE ORDER." message is displayed on order confirmation page

    Examples:

      | name                 | password | productName1    | productName2 | country |
      | manohar123@gmail.com | Test@123 | ADIDAS ORIGINAL | ZARA COAT 3  | india   |
