Feature: Delete a booking and verify the deletion
    Scenario: Delete a booking and verify it was deleted
        Given I create a booking and get ID
        And I send a POST request to get a token for deletion
        When I send a DELETE request to delete the booking
        Then Status code should be 201