package studyguide.objects;

/*
 * SINGLETON PATTERN
 *
 * Goal:
 * There should be only one AppConfig object in the whole program.
 *
 * Why:
 * Configuration is usually shared by the whole application. If every class
 * creates its own AppConfig, different parts of the program could accidentally
 * use different settings.
 */
public final class AppConfig {
    /*
     * This is the single object.
     * static = belongs to the class, not to a normal object.
     * final = after it is assigned, it cannot point to another AppConfig.
     */
    private static final AppConfig INSTANCE = new AppConfig();

    /*
     * private constructor = code outside this class cannot call:
     * new AppConfig()
     *
     * That is how the class blocks other code from creating more instances.
     */
    private AppConfig() {
    }

    /*
     * Public access point.
     * Everyone who needs configuration must call this method, and this method
     * always returns the exact same INSTANCE object.
     */
    public static AppConfig getInstance() {
        return INSTANCE;
    }

    public String getAppName() {
        return "StudyGuide";
    }

    public String getVersion() {
        return "1.0";
    }
}

