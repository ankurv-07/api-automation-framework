package client;

import config.Config;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import model.request.LoginRequest;

public class AuthClient {

    public static Response login() {

        LoginRequest request = new LoginRequest(
                Config.getEmail(),
                Config.getProjectId()
        );

        return RestAssured
                .given()
                .baseUri(Config.getBaseUrl())
                .header("x-api-key", Config.getApiKey())
                .contentType("application/json")
                .body(request)
                .log().all()
                .when()
                .post("/api/app-users/login")
                .then()
                .log().all()
                .extract()
                .response();
    }
}