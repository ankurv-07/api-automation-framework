package utils;

import client.AuthClient;
import io.restassured.response.Response;

public class TokenManager {

    private static String token;

    public static String getToken() {

                return "";
            }
        }


//        if (token == null) {
//            generateToken();
//        }
//
//        return token;
//    }
//
//    private static void generateToken() {
//
//        Response response = AuthClient.login();
//
//        token = response.jsonPath().getString("token");
//
//        if (token == null) {
//            throw new RuntimeException("Token not generated. Check login API.");
//        }
//
//        System.out.println("Generated Token: " + token);
//    }
