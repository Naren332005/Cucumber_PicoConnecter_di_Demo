package com.training.di.context;

import java.util.HashMap;
import java.util.Map;

public class ScenarioContext {

    // Stores scenario-level data shared across step classes
    private final Map<String, Object> data = new HashMap<>();

    /**
     * Save any value using a key.
     *
     * @param key   the identifier for the stored value
     * @param value the object to store
     */
    public void set(String key, Object value) {
        data.put(key, value);
    }

    /**
     * Retrieve a stored value using its key.
     *
     * @param key the identifier for the stored value
     * @return the stored object, or null if no value exists
     */
    public Object get(String key) {
        return data.get(key);
    }

    /**
     * Checks whether a key exists in the com.training.di.context.
     *
     * @param key the key to look for
     * @return true if the key exists, false otherwise
     */
    public boolean contains(String key) {
        return data.containsKey(key);
    }

    /**
     * Clears all stored scenario data.
     */
    public void clear() {
        data.clear();
    }
}