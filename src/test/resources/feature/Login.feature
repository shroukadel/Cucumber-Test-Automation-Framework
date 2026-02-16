Feature: Login functionality
  @Positive
  Scenario: Check login functionality with valid data
    Given User opens website and navigates to login page
    When  User enters credential "Admin" and "admin123"
    Then  System redirects to Dashboard
 @Negative
  Scenario: Check login functionality with Invalid data
    Given User opens website and navigates to login page
    When  User enters credential "Adminnn" and "admin123455"
    Then  Error message should be displayed