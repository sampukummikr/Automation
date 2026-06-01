package com.automation.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * Utility class to read and load properties from config.properties.
 */
public class ConfigReader {

    private static Properties properties;
    private static final String PROPERTY_FILE_PATH = "src/test/resources/config.properties";

    static {
        try (FileInputStream fileInputStream = new FileInputStream(PROPERTY_FILE_PATH)) {
            properties = new Properties();
            properties.load(fileInputStream);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load config.properties file at path: " + PROPERTY_FILE_PATH, e);
        }
    }

    /**
     * Get property value by key.
     *
     * @param key the property key
     * @return the property value
     */
    public static String getProperty(String key) {
        String value = properties.getProperty(key);
        if (value == null) {
            throw new RuntimeException("Property '" + key + "' not found in config.properties!");
        }
        return value.trim();
    }

    /**
     * Get the configured browser type.
     *
     * @return browser name as string
     */
    public static String getBrowser() {
        return getProperty("browser");
    }

    /**
     * Get the explicit/implicit wait timeout.
     *
     * @return timeout value in seconds
     */
     public static int getTimeout() {
        return Integer.parseInt(getProperty("timeout"));
    }

    /**
     * Check if tests should run in headless mode.
     *
     * @return true if headless is configured, false otherwise
     */
    public static boolean getHeadless() {
        return Boolean.parseBoolean(getProperty("headless"));
    }

    /**
     * Get the base URL.
     *
     * @return base URL as string
     */
    public static String getBaseUrl() {
        return getProperty("baseUrl");
    }
}
