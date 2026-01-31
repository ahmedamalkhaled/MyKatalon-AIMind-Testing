Feature: STC Agent Login Scenarios

  Background:
    Given I am on the login screen

  # Scenario 1: Success (Real Data)
  Scenario: Successful Login
    When I enter email "ahmed.amal@aimindgroup.com"
    And I enter password "ahmed123"
    And I click the Login button
    Then I should see the dashboard

  # Scenario 2: Invalid Credentials
  Scenario: Invalid Credentials
    When I enter email "wrong@aimindgroup.com"
    And I enter password "wrongpass"
    And I click the Login button
    Then I should see an error message

  # Scenario 3: Empty Fields
  Scenario: Empty Fields
    When I click the Login button
    Then I should see an error message

  # Scenario 4: Invalid Format
  Scenario: Invalid Email Format
    When I enter email "invalid-email-format"
    And I enter password "ahmed123"
    And I click the Login button
    Then I should see an error message

  # Scenario 5: Server Error
  Scenario: Server Error
    When I enter email "error@aimindgroup.com"
    And I enter password "ahmed123"
    And I click the Login button
    Then I should see an error message