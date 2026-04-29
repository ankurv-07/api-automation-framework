package validation;

import io.restassured.response.Response;

public class ValidationUtil {

    public static void validateStatusCode(Response response, int expected) {
        response.then().statusCode(expected);
    }

    public static void validateDataNotEmpty(Response response) {
        if (response.jsonPath().getList("data").isEmpty()) {
            throw new AssertionError("Data is empty");
        }
    }

    public static void validateFieldNotNull(Response response, String path) {
        if (response.jsonPath().get(path) == null) {
            throw new AssertionError(path + " is null");
        }
    }

    public static void validateFieldGreaterThan(Response response, String path, int value) {
        Number actual = response.jsonPath().get(path);
        if (actual == null || actual.intValue() <= value) {
            throw new AssertionError(path + " is not greater than " + value);
        }
    }
}