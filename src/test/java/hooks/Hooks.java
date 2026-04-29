package hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;
import io.restassured.parsing.Parser;
import spec.RequestSpec;
import utils.AllureUtil;
import utils.TestContext;

public class Hooks {

    @Before
    public void setup() {

        RestAssured.reset();
        RestAssured.defaultParser = Parser.JSON;

        RestAssured.filters(new AllureRestAssured());


        RestAssured.requestSpecification = RequestSpec.getSpec();
    }

    @After
    public void attach(Scenario scenario) {

        if (TestContext.getResponse() != null) {


            AllureUtil.attachResponse(TestContext.getResponse());

            if (scenario.isFailed()) {
                AllureUtil.attachResponse(TestContext.getResponse());
            }
        }
    }
    public void tearDown() {
        TestContext.clear();
    }
}