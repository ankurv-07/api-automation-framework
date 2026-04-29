package utils;

import io.restassured.response.Response;

public class TestContext {

    private static ThreadLocal<Response> response = new ThreadLocal<>();
    private static ThreadLocal<String> productId = new ThreadLocal<>();


    public static void setResponse(Response res) {
        response.set(res);
    }

    public static Response getResponse() {
        return response.get();
    }

    // ===== PRODUCT ID =====
    public static void setProductId(String id) {
        productId.set(id);
    }

    public static String getProductId() {
        return productId.get();
    }

    // ===== CLEANUP (VERY IMPORTANT) =====
    public static void clear() {
        response.remove();
        productId.remove();
    }
}