package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class CreateBookingSteps {

    private Response response;
    private String BASE_URL;

    @Given("the API base URL is set for booking")
    public void the_api_base_url_is_set_for_booking() {
        BASE_URL = "https://restful-booker.herokuapp.com";
    }
    @When("I send a POST request to create a booking")
    public void i_send_a_post_request_to_create_a_booking() {

        // Create booking dates map
        Map<String, String> bookingDates = new HashMap<>();
        bookingDates.put("checkin", "2018-01-01");
        bookingDates.put("checkout", "2019-01-01");

        // Create main booking map
        Map<String, Object> bookingData = new HashMap<>();
        bookingData.put("firstname", "Degurru");
        bookingData.put("lastname", "Wa Florah");
        bookingData.put("totalprice", 500);
        bookingData.put("depositpaid", true);
        bookingData.put("bookingdates", bookingDates);
        bookingData.put("additionalneeds", "Breakfast");



        // Send POST request
        response = given()
                .baseUri(BASE_URL)
                .header("Content-Type", "application/json")
                .body(bookingData)
                .when()
                .post("/booking");

        System.out.println("data booking" + bookingData);

    }
    @Then("the successful response status code should be {int}")
    public void the_successful_response_status_code_should_be(Integer statusCode) {
        response.then().statusCode(statusCode);
    }
    @Then("the response should contain the firstname {string}")
    public void the_response_should_contain_the_firstname(String firstname) {
      System.out.println(response.then().body("booking.firstname", equalTo(firstname)));
    }
}
