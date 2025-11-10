Feature: Update and verify booking
    Scenario: Update a booking and verify its details
        Given I create a new booking and get ID
        And I send a POST request to get a token for updating
        When I send a PUT request to update the created booking
        And I send a GET request using booking ID
        Then the booking details should match the updated booking