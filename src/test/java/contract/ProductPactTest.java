package contract;

import au.com.dius.pact.consumer.*;
import au.com.dius.pact.consumer.dsl.PactDslWithProvider;
import au.com.dius.pact.consumer.junit.PactProviderRule;
import au.com.dius.pact.consumer.junit.PactVerification;
import au.com.dius.pact.core.model.RequestResponsePact;
import au.com.dius.pact.core.model.annotations.Pact;
import org.junit.Rule;
import org.junit.Test;
import io.restassured.parsing.Parser;
import io.restassured.RestAssured;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class ProductPactTest {

    @Rule
    public PactProviderRule mockServer =
            new PactProviderRule("ProductProvider", this);

    @Pact(consumer = "ProductConsumer")
    public RequestResponsePact createPact(PactDslWithProvider builder) {

        return builder
                .given("products exist")
                .uponReceiving("get products request")
                .path("/api/collections/products/records")
                .method("GET")
                .willRespondWith()
                .status(200)
                .body("{\"data\":[]}")
                .toPact();
    }


    @Test
    @PactVerification
    public void testPact() {

        RestAssured.defaultParser = Parser.JSON;

        given()
                .baseUri(mockServer.getUrl())
                .when()
                .get("/api/collections/products/records")
                .then()
                .statusCode(200)
                .body("data", notNullValue());
    }
}