package utils;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import java.util.function.Supplier;

public class RetryUtil {

    public static Response execute(Supplier<Response> request) {

        int attempt = 0;

        while (attempt < 3) {

            Response res = request.get();

            if (res.getStatusCode() < 500) {
                return res;
            }

            attempt++;

            RestAssured.reset();
        }

        return request.get();
    }
}