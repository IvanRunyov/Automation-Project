package context;

import lombok.Getter;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * Feature-scoped context for sharing data between scenarios within the same feature file (pgw approach).
 * Cleared when moving to a new feature. Must be cleared manually in hooks via clear() when feature changes.
 */
@Component
public class FeatureContext {

    private static final ThreadLocal<Map<String, Object>> CONTEXT = ThreadLocal.withInitial(HashMap::new);

    @Getter
    private static FeatureContext instance;

    public FeatureContext() {
        instance = this;
    }

    public void set(String key, Object value) {
        CONTEXT.get().put(key, value);
    }

    public Object get(String key) {
        return CONTEXT.get().get(key);
    }

    @SuppressWarnings("unchecked")
    public <T> T get(String key, Class<T> type) {
        Object value = CONTEXT.get().get(key);
        return value != null ? (T) value : null;
    }

    public <T> T getOrDefault(String key, T defaultValue) {
        Object value = CONTEXT.get().get(key);
        return value != null ? (T) value : defaultValue;
    }

    public boolean contains(String key) {
        return CONTEXT.get().containsKey(key);
    }

    public void remove(String key) {
        CONTEXT.get().remove(key);
    }

    /**
     * Clears the feature context. Call this in @Before hook when feature URI changes.
     */
    public void clear() {
        CONTEXT.get().clear();
    }
}
