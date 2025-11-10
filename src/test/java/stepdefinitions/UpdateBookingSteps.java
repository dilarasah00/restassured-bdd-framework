package stepdefinitions;
import io.restassured.response.Response;
import io.cucumber.java.en.*;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;
import helpers.ApiClient;

import java.util.Map;

import static io.restassured.RestAssured.baseURI;


public class UpdateBookingSteps {

    private Response response;
    private int bookingId;
    private String token;

    @Given("I create a new booking and get ID")
    public void create_a_new_booking(){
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

    @And("I send a POST request to get a token for updating")
    public void get_token_to_update(){

        String tokenCredentials = """
                {
                    "username" : "admin",
                    "password" : "password123"
                }""";
        response = ApiClient.postRequest("/auth", tokenCredentials,null);
        token = response.jsonPath().getString("token");

    }

    @When("I send a PUT request to update the created booking")
    public void update_the_booking(){
        String updateBody = """
                {
                          "firstname": "TestNameforUpdate",
                          "lastname": "TestLastNameforUpdate",
                          "totalprice": 111,
                          "depositpaid": true,
                          "bookingdates": {
                            "checkin": "2025-01-01",
                            "checkout": "2025-01-10"
                          },
                          "additionalneeds": "Test-BreakfastforUpdate"
                        }
                """;
        response= ApiClient.putRequest("/booking/" + bookingId, updateBody, Map.of("Cookie","token=" + token));

    }

    @And("I send a GET request using booking ID")
    public void get_updated_booking(){
        response = ApiClient.getRequest("/booking/" + bookingId);
    }

    @Then("the booking details should match the updated booking")
    public void check_updated_booking(){
        response.then().statusCode(200);
        assertThat(response.jsonPath().getString("firstname"),equalTo("TestNameforUpdate"));
        assertThat(response.jsonPath().getString("lastname"),equalTo("TestLastNameforUpdate"));
        assertThat(response.jsonPath().getString("additionalneeds"),equalTo("Test-BreakfastforUpdate"));
    }

}