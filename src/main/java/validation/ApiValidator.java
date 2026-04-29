package validation;

import constants.StatusCode;
import io.restassured.response.Response;
import org.hamcrest.Matchers;

public class ApiValidator {

    public static void validateSuccess(Response response) {

        int status = response.getStatusCode();

        if (status != StatusCode.OK && status != StatusCode.CREATED) {
            throw new AssertionError("Expected 200/201 but got: " + status);
        }
    }

    public static void validateByMethod(Response response, String method) {

        int status = response.getStatusCode();

        switch (method) {

            case "GET":
                if (status != StatusCode.OK)
                    throw new AssertionError("GET failed: " + status);

                response.then()
                        .body("data.size()", Matchers.greaterThan(0))
                        .body("data[0].data.name", Matchers.notNullValue());
                break;

            case "POST":
                if (status != StatusCode.CREATED)
                    throw new AssertionError("POST failed: " + status);

                response.then()
                        .body("data.data.name", Matchers.notNullValue()); // ✅ FIX
                break;

            case "PUT":
                if (status != StatusCode.OK)
                    throw new AssertionError("PUT failed: " + status);

                response.then()
                        .body("data.data.name", Matchers.notNullValue());
                break;

            case "DELETE":
                if (status != StatusCode.OK && status != 204)
                    throw new AssertionError("DELETE failed: " + status);
                break;

            default:
                throw new AssertionError("Unknown method: " + method);
        }
    }

    public static void validateSmart(Response response) {

        int status = response.getStatusCode();

        if (status == 200) {

            // Try array structure first (GET list)
            try {
                response.then()
                        .body("data.size()", org.hamcrest.Matchers.greaterThan(0))
                        .body("data[0].data.name", org.hamcrest.Matchers.notNullValue());
            } catch (AssertionError e) {

                // Fallback → single object (GET by ID)
                response.then()
                        .body("data.data.name", org.hamcrest.Matchers.notNullValue());
            }

        } else if (status == 201) {

            // POST response
            response.then()
                    .body("data.data.name", org.hamcrest.Matchers.notNullValue());

        } else if (status == 204) {
            // DELETE → no content
            return;

        } else {
            throw new AssertionError("Unexpected status: " + status);
        }
    }
}