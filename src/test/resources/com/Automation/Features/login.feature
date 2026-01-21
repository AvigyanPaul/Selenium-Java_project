Feature: This feature file is to launch Linkedin

  @Sanity
  Scenario: To validate launch
    Given user validate login header
    When user enters username "Admin" and password "admin123"
    And user clicks on login button
    Then user should be navigated to dashboard page
