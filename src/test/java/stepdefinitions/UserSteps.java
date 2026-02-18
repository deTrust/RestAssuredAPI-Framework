package stepdefinitions;

import io.cucumber.java.en.*;
import io.restassured.response.Response;
import org.junit.Assert;
import org.junit.BeforeClass;

import java.util.List;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class UserSteps {

    private Response response;
    private String BASE_URL;

    @Given("the API base URL is set")
    public void the_api_base_url_is_set() {

        BASE_URL = "https://restful-booker.herokuapp.com"; // public API
        System.out.println("Base URL: " + BASE_URL);
    }

    @When("I send a GET request to get all bookings")
    public void i_send_a_get_request_to_all_bookings() {

        response = given()
                .baseUri(BASE_URL)
                .when()
                .get("/booking");

        // Log response details
        System.out.println("GET /booking Response time: " + response.time() + " ms");
        System.out.println("Response status: " + response.statusCode());
        System.out.println("Response body: " + response.asString());

    }

    @Then("the response status code should be {int}")
    public void the_response_status_code_should_be(Integer expectedStatusCode) {
        System.out.println("response code "+  response.statusCode());
        int actualStatusCode = response.statusCode();
        System.out.println("Expected: " + expectedStatusCode + ", Actual: " + actualStatusCode);
        Assert.assertEquals("Unexpected status code!", expectedStatusCode.intValue(), actualStatusCode);
    }
    @Then("the response should contain the user {string}")
    public void the_response_should_contain_the_user(String bookingId) {

        // Extract all booking IDs from JSON
        List<Integer> bookingIds = response.jsonPath().getList("bookingid");
        System.out.println("Booking IDs found: " + bookingIds);

        // Check if the specific ID exists
        boolean idExists = bookingIds.contains(Integer.parseInt(bookingId));

        System.out.println("Is booking ID " + bookingId + " present? " + idExists);

        Assert.assertTrue(
                "Booking ID " + bookingId + " not found in the response!",
                idExists
        );
    }

}
