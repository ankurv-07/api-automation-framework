package stepdefs;

import io.cucumber.java.en.Then;
import utils.KafkaUtil;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

public class KafkaSteps {

    String message;

    @Then("I validate kafka event from topic {string}")
    public void validateKafka(String topic) {

        String message = KafkaUtil.readMessageWithRetry(topic);

        System.out.println("Kafka Message: " + message);

        if (message == null) {
            System.out.println("No Kafka event (mock environment)");
        } else {
            assertThat(message, containsString("Product"));
        }

        assertThat(message, notNullValue());
    }
}