package com.pszewczykpl.patterns.creational;

import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Thread-safe Singleton implemented via the Initialization-on-demand holder idiom.
 */
public final class ConfigRegistry {
    private final Map<String, String> values = new ConcurrentHashMap<>();

    private ConfigRegistry() {
    }

    private static final class Holder {
        private static final ConfigRegistry INSTANCE = new ConfigRegistry();
    }

    public static ConfigRegistry getInstance() {
        return Holder.INSTANCE;
    }

    public void set(String key, String value) {
        if (key == null || key.trim().isEmpty()) {
            throw new IllegalArgumentException("Configuration key must not be empty");
        }
        values.put(key, value);
    }

    public String get(String key, String defaultValue) {
        return values.getOrDefault(key, defaultValue);
    }

    public Map<String, String> snapshot() {
        return Collections.unmodifiableMap(values);
    }

    public void clear() {
        values.clear();
    }
}
