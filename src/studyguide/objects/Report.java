package studyguide.objects;

/**
 * Abstract class example.
 *
 * An abstract class can contain:
 * - normal fields
 * - constructors
 * - normal implemented methods
 * - abstract methods that subclasses must implement
 */
public abstract class Report {
    private final String title;

    public Report(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    /*
     * Normal implemented method.
     * Every subclass receives this behavior automatically.
     */
    public String header() {
        return "=== " + title + " ===";
    }

    /*
     * Abstract method.
     * The parent class says WHAT must exist, but not HOW it is built.
     */
    public abstract String body();

    public String fullText() {
        return header() + "\n" + body();
    }
}

