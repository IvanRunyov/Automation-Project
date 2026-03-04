package context;

/**
 * Shared keys for ScenarioContext and FeatureContext (pgw approach).
 */
public final class ContextKeys {

    private ContextKeys() {
    }

    // API context keys
    public static final String USER_RESPONSE = "userResponse";
    public static final String PET_REQUEST = "petRequest";
    public static final String PET_RESPONSE = "petResponse";

    // UI context keys
    public static final String LOGGED_IN = "loggedIn";
}
