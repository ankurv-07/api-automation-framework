package client;

import config.Config;
import constants.ApiPaths;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import utils.ResilienceUtil;

public class ProductClient {

    public static Response getProducts() {

        return RestAssured
                .given()
                .baseUri(Config.getBaseUrl())
                .header("x-api-key", Config.getApiKey())
                .queryParam("project_id", Config.getProjectId())
                .log().all()
                .when()
                .get(ApiPaths.PRODUCTS)
                .then()
                .log().all()
                .extract()
                .response();
    }

    public static Response createProduct(String payload) {

        return RestAssured
                .given()
                .baseUri(Config.getBaseUrl())
                .header("x-api-key", Config.getApiKey())
                .contentType("application/json")
                .body(payload)
                .log().all()
                .when()
                .post(ApiPaths.PRODUCTS)
                .then()
                .log().all()
                .extract()
                .response();
    }

    public static Response getProductById(String id) {
        return RestAssured
                .given()
                .baseUri(Config.getBaseUrl())
                .header("x-api-key", Config.getApiKey())
                .log().all()
                .when()
                .get("/api/collections/products/records/" + id)
                .then()
                .log().all()
                .extract()
                .response();
    }

    public static Response updateProduct(String id, String payload) {
        return RestAssured
                .given()
                .baseUri(Config.getBaseUrl())
                .header("x-api-key", Config.getApiKey())
                .contentType("application/json")
                .body(payload)
                .log().all()
                .when()
                .put("/api/collections/products/records/" + id)
                .then()
                .log().all()
                .extract()
                .response();
    }

    public static Response deleteProduct(String id) {
        return ResilienceUtil.execute(() ->
                RestAssured
                        .given()
                        .baseUri(Config.getBaseUrl())
                        .header("x-api-key", Config.getApiKey())
                        .queryParam("project_id", Config.getProjectId())
                        .when()
                        .get(ApiPaths.PRODUCTS)
                        .then()
                        .extract()
                        .response()
        );
    }

}