package stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import org.junit.Assert;

import static io.restassured.RestAssured.given;

public class GetUserBookingIdSteps {


    private Response response;
    private String BASE_URL;

    @Given("the API base URL is set getUser")
    public void theAPIBaseURLIsSetGetUser() {
        BASE_URL = "https://restful-booker.herokuapp.com"; // public API
        System.out.println("Base URL: " + BASE_URL);
    }
    @When("I send a GET request to get userDetails {int}")
    public void iSendAGETRequestToGetUserDetails(int getBookingID) {
        response = given()
                .baseUri(BASE_URL)
                .when()
                .get("/booking/" + getBookingID);
    }
    @When("the response userDetails status code should be {int}")
    public void theResponseUserDetailsStatusCodeShouldBe(Integer expectedStatusCode) {
        System.out.println("response code "+  response.statusCode());
        int actualStatusCode = response.statusCode();
        System.out.println("Expected: " + expectedStatusCode + ", Actual: " + actualStatusCode);
        Assert.assertEquals("Unexpected status code!", expectedStatusCode.intValue(), actualStatusCode);
    }
    @And("the response should contain the user firstName {string}")
    public void theResponseShouldContainTheUserFirstName(String arg0) {

        response.body().jsonPath();
        String firstname = response.body().jsonPath().getString("firstname");
        String lastname = response.body().jsonPath().getString("lastname");
        System.out.println("response firstname "+ firstname );
        System.out.println("response lastname  "+ lastname  );
    }



}
