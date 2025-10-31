Feature: User Login
  As a registered user
  I want to log in to the website
  So that I can access my account

  @Smoke
  Scenario: Login with valid credentials
    Given User launches the application
    When User enters username "Satyaprasad18" and password "Satyaprasad10@"
    And Clicks on Sign in button
    Then User should be logged in successfully
