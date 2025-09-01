package stepdefinitions;

import base.BaseTest;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class UserApiSteps extends BaseTest {

    private io.restassured.response.Response response;

    @Given("I set the request specification")
    public void i_set_the_request_specification() {
        // Already handled in BaseTest
    }

    @When("I send GET request to {string}")
    public void i_send_get_request_to(String endpoint) {
        response = given().spec(request).when().get(endpoint);
    }

    @Then("the response status code should be {int}")
    public void the_response_status_code_should_be(Integer statusCode) {
        response.then().statusCode(statusCode);
    }

    @Then("the response should contain {string} as {string}")
    public void the_response_should_contain_as(String key, String value) {
        response.then().body(key, equalTo(value));
    }
}
