Feature: Calculator Test


  Scenario: Simple Sum
    Given I open calculator app
    And I click number delapan
    And I click plus
    And I clik number sembilan
    When I click equal
    Then I should see "17" di layar