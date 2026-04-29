package client;

import config.Config;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import spec.RequestSpec;
import utils.RetryUtil;

public class UserClient {

    public static Response getUser(int id) {

        return RetryUtil.execute(() ->
                RestAssured
                        .given(RequestSpec.getSpec())
                        .log().all()
                        .pathParam("id", id)
                        .when()
                        .get("/api/users/{id}")
                        .then()
                        .log().all()
                        .extract()
                        .response()
        );

    }
}
