package utils;

import io.qameta.allure.Allure;
import io.restassured.response.Response;

public class AllureUtil {

    public static void attachResponse(Response response) {
        if (response != null) {
            Allure.addAttachment("Response", response.asPrettyString());
        }
    }

    public static void attachRequest(String payload) {
        if (payload != null) {
            Allure.addAttachment("Request", payload);
        }
    }
}