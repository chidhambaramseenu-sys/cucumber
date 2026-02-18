Feature: Login functionality

Background:
    Given user is on login page
    And user clicks on login button


@Regression
  Scenario: Login with valid credentials
    When user enters valid username and password
    And user clicks on login button
    Then user unable to login takes the Screenshot
    Then user should not be navigated to home page
    And close the browser

    

@Sanity
  Scenario Outline: Login with valid credentials
    When user enters valid "<username>" and "<password>"
    And user clicks on login button
    Then user unable to login takes the "<name>" Screenshot
    Then user should be navigated to home page
    And close the browser

  Examples:
  |username|password|name|
  |standard_user|secret_sauce|validct|