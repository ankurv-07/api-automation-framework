package utils;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Map;

public class JsonUtil {

    public static String loadJson(String path) {
        try {
            return new String(Files.readAllBytes(Paths.get("src/test/resources/" + path)));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static String buildPayload(String template, Map<String, String> values) {

        for (Map.Entry<String, String> entry : values.entrySet()) {
            template = template.replace("${" + entry.getKey() + "}", entry.getValue());
        }

        return template;
    }
}