Feature: Login Functionality

  Scenario: Successful login with valid credentials
    Given user is on the login page
    When user enters valid username and password
    And clicks on the login button
    Then user should be logged in successfully

  Scenario: Invalid login with wrong password
    Given user is on the login page
    When user enters valid username but wrong password
    And clicks on the login button
    Then an error message should be displayed
