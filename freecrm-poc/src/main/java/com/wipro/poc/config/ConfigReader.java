package com.wipro.poc.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/** Loads config.properties from the classpath - no hard-coded machine paths. */
public final class ConfigReader {
    private static final Properties PROPS = new Properties();

    static {
        try (InputStream in = ConfigReader.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (in == null) throw new IllegalStateException("config.properties not found on classpath");
            PROPS.load(in);
        } catch (IOException e) {
            throw new IllegalStateException("Unable to load config.properties", e);
        }
    }

    private ConfigReader() {}

    /** System property (-Dkey=value) overrides the file, handy for CI. */
    public static String get(String key) {
        return System.getProperty(key, PROPS.getProperty(key));
    }

    public static int getInt(String key) {
        return Integer.parseInt(get(key).trim());
    }

    public static boolean getBool(String key) {
        return Boolean.parseBoolean(get(key).trim());
    }
}
