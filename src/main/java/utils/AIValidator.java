package utils;

import io.restassured.response.Response;

import static validation.ApiValidator.validateSmart;

public class AIValidator {

    public static void validate(Response response) {

        String body = response.asPrettyString();

        // Basic anomaly detection
        if (body == null || body.isEmpty()) {
            throw new AssertionError("Empty response detected");
        }

        if (body.contains("error")) {
            throw new AssertionError("Error found in response: " + body);
        }

        if (body.contains("null")) {
            System.out.println("⚠️ Warning: Null values detected in response");
        }

        System.out.println("✅ AI Validation Passed");
    }

    public static void validateWithAI(Response response) {

        validateSmart(response); // existing logic

        String body = response.asPrettyString();

        if (body.contains("error")) {
            throw new AssertionError("AI detected error pattern in response");
        }

        if (body.length() < 20) {
            System.out.println("⚠️ Suspiciously small response");
        }
    }
}