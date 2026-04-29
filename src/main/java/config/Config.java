package config;

import java.io.InputStream;
import java.util.Properties;

public class Config {
    private static Properties prop = new Properties();

    static {
        try {
            InputStream is = Config.class.getClassLoader()
                    .getResourceAsStream("config.properties");
            prop.load(is);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static String getBaseUrl() {

        return prop.getProperty("baseUrl");
    }

    public static String getApiKey() {
        return prop.getProperty("apiKey");
    }

    public static String getEmail() {
        return prop.getProperty("email");
    }

    public static String getProjectId() {
        return prop.getProperty("projectId");
    }
}

