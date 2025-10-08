package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import utils.ConfigManager;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class ZipSteps {

    private Response response;
    private final String baseUrl = ConfigManager.getInstance().getProperty("base.url");

    @Given("The Zippopotam API is Accessible")
    public void the_zippopotam_api_is_accessible() {
        // Simple check to ensure API is reachable (optional)
        given()
                .when()
                .get(baseUrl + "/us/90210")
                .then()
                .statusCode(200);
    }

    @When("I request details for country {string} and postal code {string}")
    public void i_request_details_for_country_and_postal_code(String country, String postalcode) {
        response = given()
                .baseUri(baseUrl)
                .when()
                .get("/" + country + "/" + postalcode);
    }

    @Then("The response status code should be {int}")
    public void the_response_status_code_should_be(Integer statusCode) {
        response.then().statusCode(statusCode);
    }

    @Then("The country should be {string}")
    public void the_country_should_be(String expectedCountry) {
        response.then().body("country", equalTo(expectedCountry));
    }

    @Then("The place name should be {string}")
    public void the_place_name_should_be(String expectedPlace) {
        response.then().body("places[0].'place name'", equalTo(expectedPlace));
    }

    @Then("The state should be {string}")
    public void the_state_should_be(String expectedState) {
        response.then().body("places[0].state", equalTo(expectedState));
    }


}
