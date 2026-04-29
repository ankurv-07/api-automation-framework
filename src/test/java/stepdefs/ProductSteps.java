package stepdefs;

import client.ProductClient;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import utils.AllureUtil;
import utils.KafkaUtil;
import utils.TestContext;
import validation.ApiValidator;

import java.util.HashMap;
import java.util.Map;

import static constants.StatusCode.CREATED;
import static constants.StatusCode.OK;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.CoreMatchers.notNullValue;
import static org.hamcrest.MatcherAssert.assertThat;

public class ProductSteps {

    Response response;

    @When("I fetch products")
    @Step("Fetch all products")
    public void getProducts() {

        response = ProductClient.getProducts();
        TestContext.setResponse(response);
    }

    @When("I create product dynamically")
    @Step("Create product with dynamic payload")
    public void createProduct() {

        String template = utils.JsonUtil.loadJson("payloads/create-product.json");

        Map<String, String> data = new HashMap<>();
        data.put("name", "Product_" + System.currentTimeMillis());
        data.put("price", "5000");
        data.put("category", "Test");
        data.put("inStock", "true");

        String payload = utils.JsonUtil.buildPayload(template, data);

        AllureUtil.attachRequest(payload);

        response = ProductClient.createProduct(payload);
        TestContext.setResponse(response);

        // 🔥 STORE PRODUCT ID (CRUCIAL FOR CHAINING)
        String productId = response.jsonPath().getString("data.id");
        TestContext.setProductId(productId);

        System.out.println("Created Product ID: " + productId);
    }

    @When("I fetch created product")
    @Step("Fetch created product by ID")
    public void getCreatedProduct() {

        String id = TestContext.getProductId();

        response = ProductClient.getProductById(id);
        TestContext.setResponse(response);
    }

    @When("I update the product")
    @Step("Update product")
    public void updateProduct() {

        String id = TestContext.getProductId();

        String payload = """
        {
            "data": {
                "name": "Updated Product",
                "price": 9999,
                "category": "Updated",
                "in_stock": true
            }
        }
        """;

        AllureUtil.attachRequest(payload);

        response = ProductClient.updateProduct(id, payload);
        TestContext.setResponse(response);
    }

    @When("I delete the product")
    @Step("Delete product")
    public void deleteProduct() {

        String id = TestContext.getProductId();

        response = ProductClient.deleteProduct(id);
        TestContext.setResponse(response);
    }

    @Then("validate product API")
    @Step("Validate API response")
    public void validate_product_api() {

        ApiValidator.validateSmart(response);
    }

    @Then("validate product contract")
    @Step("Validate API schema contract")
    public void validate_product_contract() {

        int status = response.getStatusCode();

        if (status == OK) {
            response.then()
                    .body(matchesJsonSchemaInClasspath("schema/product-get-schema.json"));

        } else if (status == CREATED) {
            response.then()
                    .body(matchesJsonSchemaInClasspath("schema/product-post-schema.json"));
        }
    }

    @Then("products should be returned")
    public void validateProducts() {

        ApiValidator.validateSmart(response);
    }

}