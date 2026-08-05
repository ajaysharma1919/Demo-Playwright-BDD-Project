Feature: Login Functionality

  Background:
    Given the user is on the login page

  @smoke @positive
  Scenario: Successful login with valid credentials
    When the user enters email "ajay@example.com" and password "abc123"
    And clicks on the login button
    Then the user should be redirected to the dashboard

  @regression @negative
  Scenario Outline: Unsuccessful login with various invalid data combinations
    When the user enters email "<email>" and password "<password>"
    And clicks on the login button
    Then the system should display the corresponding error message "<expectedErrorMessage>"

    Examples:
      | email                     | password      | expectedErrorMessage                                                 |
      | wronguser@programming.com | wrongpass     | Login was unsuccessful. Please correct the errors and try again.     |
      |                           | Password123!  | No customer account found                                            |
      | invalid-email-format      | Password123!  | Please enter a valid email address.                                  |

  Scenario: Validate Forgot Password link
    When the user clicks on the Forgot Password link
    Then the user should be redirected to the password reset page

  Scenario: Validate Remember Me checkbox
    When the user checks the Remember Me checkbox
    Then the checkbox should remain selected

  Scenario: Validate password field is masked for security
    Then the password field should be masked