package hooks;

import context.FeatureContext;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

/**
 * Clears FeatureContext when a new feature file is started (pgw approach).
 * Discovered by Cucumber via glue - do not add @Component (causes duplicate bean).
 */
public class FeatureContextHook {

    private static final ThreadLocal<String> LAST_FEATURE_URI = new ThreadLocal<>();

    @Before(order = 0)
    public void clearFeatureContextOnNewFeature(Scenario scenario) {
        String currentUri = scenario.getUri().toString();
        if (!currentUri.equals(LAST_FEATURE_URI.get())) {
            FeatureContext instance = FeatureContext.getInstance();
            if (instance != null) {
                instance.clear();
            }
            LAST_FEATURE_URI.set(currentUri);
        }
    }
}
