Feature: User API Tests

  Scenario: Get single user by ID
    Given I set the request specification
    When I send GET request to "/users/2"
    Then the response status code should be 200
    And the response should contain "data.first_name" as "Janet"
