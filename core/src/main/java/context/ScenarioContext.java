package context;

import io.cucumber.spring.ScenarioScope;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * Scenario-scoped context for sharing data between steps within a single scenario (pgw approach).
 * Automatically cleared when the scenario ends.
 */
@Component
@ScenarioScope
public class ScenarioContext {

    private final Map<String, Object> context = new HashMap<>();

    public void set(String key, Object value) {
        context.put(key, value);
    }

    public Object get(String key) {
        return context.get(key);
    }

    @SuppressWarnings("unchecked")
    public <T> T get(String key, Class<T> type) {
        Object value = context.get(key);
        return value != null ? (T) value : null;
    }

    public <T> T getOrDefault(String key, T defaultValue) {
        Object value = context.get(key);
        return value != null ? (T) value : defaultValue;
    }

    public boolean contains(String key) {
        return context.containsKey(key);
    }

    public void remove(String key) {
        context.remove(key);
    }

    public void clear() {
        context.clear();
    }
}
