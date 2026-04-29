package stepdefs;

import client.UserClient;
import io.cucumber.java.en.*;
import io.restassured.response.Response;

public class UserSteps {

    Response response;

    @When("I call user API with id {int}")
    public void callApi(int id) {
        response = UserClient.getUser(id);
    }

    @Then("response status should be {int}")
    public void validate(int status) {
        response.then().statusCode(status);
    }
}