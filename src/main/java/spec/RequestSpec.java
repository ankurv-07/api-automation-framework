package spec;

import config.Config;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;
import utils.TokenManager;

public class RequestSpec {

    public static RequestSpecification getSpec() {

        return new RequestSpecBuilder()
                .setBaseUri(Config.getBaseUrl())
                .addHeader("Authorization", "Bearer " + TokenManager.getToken())
                .setContentType("application/json")
                .build();
    }
}