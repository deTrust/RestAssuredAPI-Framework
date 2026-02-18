Feature: Create a new booking

  Scenario: Successfully create a new booking
    Given the API base URL is set for booking
    When I send a POST request to create a booking
    Then the successful response status code should be 200
    And the response should contain the firstname "Degurru"