package com.mycompany.framework.config;

import java.io.InputStream;
import java.util.Properties;

public class ConfigManager {
    private static final Properties props = new Properties();

    static {
        try (InputStream in = ConfigManager.class.getClassLoader().getResourceAsStream("config.properties")) {
            props.load(in);
        } catch (Exception e) {
            throw new RuntimeException("Failed to load config.properties", e);
        }
    }

    public static String get(String key) {
        return props.getProperty(key);
    }

    public static String getEnv() {
        String sysEnv = System.getProperty("env");
        if (sysEnv != null && !sysEnv.isEmpty()) return sysEnv;
        return props.getProperty("env");
    }

    public static String getBaseUrl() {
        String env = getEnv();
        return get(env + ".baseUrl");
    }

    public static String getApiBase() {
        String env = getEnv();
        return get(env + ".apiBase");
    }

    public static String getBrowser() {
        String browser = System.getProperty("browser");
        if (browser != null && !browser.isEmpty()) return browser;
        return get("browser");
    }
}
