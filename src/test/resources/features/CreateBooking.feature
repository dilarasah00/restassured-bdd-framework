Feature: Create and verify booking
    Scenario: Create a new booking and verify it by ID
        Given I have valid booking details
        When I send a POST request to create a booking
        Then I should get a valid booking ID
        And I send a GET request with that booking ID
        Then the booking details should match the created data
