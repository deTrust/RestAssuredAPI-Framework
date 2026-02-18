
Feature: User API Tests

Scenario: Get userDetails by bookingID
Given the API base URL is set getUser
When I send a GET request to get userDetails 401
Then the response userDetails status code should be 200
And the response should contain the user firstName "Josh"