package com.example.framework.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class ConfigReader {
    private static final Properties PROPERTIES = new Properties();
    private static final String DEFAULT_ENV = "default";

    static {
        loadProperties("config.properties");
        String env = System.getProperty("env", PROPERTIES.getProperty("env", DEFAULT_ENV));
        if (!DEFAULT_ENV.equals(env)) {
            loadProperties("config-" + env + ".properties");
        }
    }

    private static void loadProperties(String resourceName) {
        try (InputStream stream = ConfigReader.class.getClassLoader().getResourceAsStream(resourceName)) {
            if (stream != null) {
                PROPERTIES.load(stream);
            }
        } catch (IOException e) {
            throw new IllegalStateException("Unable to load configuration " + resourceName, e);
        }
    }

    private ConfigReader() {
        // utility class
    }

    public static String get(String key) {
        return PROPERTIES.getProperty(key);
    }

    public static String get(String key, String defaultValue) {
        return PROPERTIES.getProperty(key, defaultValue);
    }
}
