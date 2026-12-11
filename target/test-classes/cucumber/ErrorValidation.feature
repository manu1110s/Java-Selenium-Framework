@NegativeTests
Feature: Error validations of the ecommerce website
  I want to use this template for my feature file



  Scenario Outline: Negative Test for logging in.
    Given user is on the Landing Page of Ecommerce website
    When Login with username <name> and password <password>
    Then "Incorrect email or password." message is displayed

    Examples:

      | name                 | password | 
      | manohar000@gmail.com | Test@123 | 
