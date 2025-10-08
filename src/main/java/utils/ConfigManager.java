package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigManager {

    // Singleton instance of ConfigManager
    private static ConfigManager instance;
    private static final Object lock = new Object();
    private Properties properties;
    private final String propertyFilePath = "src/test/resources/config.properties";

    // Private constructor to prevent direct instantiation
    private ConfigManager() {
        properties = new Properties();
        try (FileInputStream fis = new FileInputStream(propertyFilePath)) {
            properties.load(fis);
        } catch (IOException e) {
            throw new RuntimeException(" Failed to load config file: " + propertyFilePath, e);
        }
    }

    // Get singleton instance (thread-safe)
    public static ConfigManager getInstance() {
        if (instance == null) {
            synchronized (lock) {
                instance = new ConfigManager();
            }
        }
        return instance;
    }

    // Retrieve property value by key
    public String getProperty(String key) {
        String value = properties.getProperty(key);
        if (value == null || value.trim().isEmpty()) {
            throw new RuntimeException("Property not found in config file: " + key);
        }
        return value.trim();
    }

}
