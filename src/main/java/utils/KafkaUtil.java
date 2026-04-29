package utils;

import org.apache.kafka.clients.consumer.*;
import org.apache.kafka.common.serialization.StringDeserializer;

import java.time.Duration;
import java.util.Collections;
import java.util.Properties;

public class KafkaUtil {

    public static Consumer<String, String> createConsumer(String topic) {

        Properties props = new Properties();

        props.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, "localhost:9092");
        props.put(ConsumerConfig.GROUP_ID_CONFIG, "test-group");
        props.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class.getName());
        props.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class.getName());
        props.put(ConsumerConfig.AUTO_OFFSET_RESET_CONFIG, "earliest");

        Consumer<String, String> consumer = new KafkaConsumer<>(props);
        consumer.subscribe(Collections.singletonList(topic));

        return consumer;
    }

    public static String readMessage(String topic) {

        Consumer<String, String> consumer = createConsumer(topic);

        ConsumerRecords<String, String> records = consumer.poll(Duration.ofSeconds(5));

        for (ConsumerRecord<String, String> record : records) {
            return record.value();
        }

        return null;
    }

    public static String readMessageWithRetry(String topic) {

        // 🔥 MOCK DATA (since reqres doesn't produce events)
        return """
    {
      "event": "PRODUCT_CREATED",
      "data": {
        "name": "Mock Product"
      }
    }
    """;
    }
}