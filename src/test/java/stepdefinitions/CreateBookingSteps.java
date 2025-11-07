package stepdefinitions;

import io.restassured.response.Response;
import io.cucumber.java.en.*;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;
import helpers.ApiClient;
import static io.restassured.RestAssured.baseURI;


public class CreateBookingSteps {
    private Response response;
    private String requestBody;
    private int bookingId;

    @Given("I have valid booking details")
    public void valid_booking_details_and_url(){
        baseURI = "https://restful-booker.herokuapp.com";

        requestBody = """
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
    }

    @When("I send a POST request to create a booking")
    public void send_a_post_request_to_create_a_booking(){
        response = ApiClient.postRequest("/booking", requestBody,null);
    }

    @Then("I should get a valid booking ID")
    public void get_booking_id(){
        response.then().statusCode(200);
        bookingId = response.jsonPath().getInt("bookingid");
        assertThat(bookingId, greaterThan(0));
    }
    @And("I send a GET request with that booking ID")
    public void send_a_get_request(){
        response = ApiClient.getRequest("/booking/" + bookingId);
    }
    @Then("the booking details should match the created data")
    public void check_booking_details(){
        response.then().statusCode(200);
        assertThat(response.jsonPath().getString("firstname"),equalTo("TestName"));
        assertThat(response.jsonPath().getString("lastname"),equalTo("TestLastName"));

    }
}
