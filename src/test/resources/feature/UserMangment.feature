Feature: Add new user
  @user
  Scenario: add multible user with different role
    Given the user is on the Add User page
    When user fills user data and clicks save
    Then new user is added successfully with a successful message

