# src/test/resources/features/login.feature
Feature: User Login Functionality
  As a registered user
  I want to log in to the system
  So that I can access my account dashboard

  Background:
    Given the user is on the login page

  Scenario Outline: Successful and Failed Login Attempts
    When the user enters username "<username>" and password "<password>"
    And clicks the login button
    Then the user should see "<message>"

    Examples:
      | username | password | message                |
      | admin    | secret   | Welcome to Dashboard   |
      | user     | wrong    | Invalid credentials    |
      |          | 12345    | Username is required   |
