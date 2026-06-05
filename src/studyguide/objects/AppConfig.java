package studyguide.objects;

/** Singleton: exactly one AppConfig instance is exposed by getInstance(). */
public final class AppConfig {
    private static final AppConfig INSTANCE = new AppConfig();

    private AppConfig() {
    }

    public static AppConfig getInstance() {
        return INSTANCE;
    }

    public String getAppName() {
        return "StudyGuide";
    }
}

