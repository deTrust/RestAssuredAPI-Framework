Feature: User API Tests

  Scenario: Get user by IDS
    Given the API base URL is set
    When I send a GET request to get all bookings
    Then the response status code should be 200
    And the response should contain the user "1178"


