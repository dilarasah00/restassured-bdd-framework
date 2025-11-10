package stepdefinitions;

import io.restassured.response.Response;
import io.cucumber.java.en.*;
import helpers.ApiClient;
import java.util.Map;

import static io.restassured.RestAssured.*;
import static org.junit.Assert.assertEquals;

public class DeleteBookingSteps {
    private Response response;
    private int bookingId;
    private String token;

    @Given("I create a booking and get ID")
    public void create_new_booking(){
        baseURI = "https://restful-booker.herokuapp.com";

        String requestBody = """
                {
                          "firstname": "TestName",
                          "lastname": "TestLastName",
                          "totalprice": 111,
                          "depositpaid": true,
                          "bookingdates": {
                            "checkin": "2025-01-01",
                            "checkout": "2025-01-10"
                          },
                          "additionalneeds": "Test-Breakfast"
                        }
                """;
        response = ApiClient.postRequest("/booking", requestBody,null);
        bookingId = response.jsonPath().getInt("bookingid");
    }

    @And("I send a POST request to get a token for deletion")
    public void get_token_to_delete(){

        String tokenCredentials = """
                {
                    "username" : "admin",
                    "password" : "password123"
                }""";
        response = ApiClient.postRequest("/auth", tokenCredentials,null);
        token = response.jsonPath().getString("token");

    }

    @When("I send a DELETE request to delete the booking")
    public void delete_booking(){
        response = ApiClient.deleteRequest("/booking/" + bookingId, Map.of("Cookie","token=" + token));
    }

    @Then("Status code should be 201")
    public void check_status_code(){
        response.then().statusCode(201);
    }

}
