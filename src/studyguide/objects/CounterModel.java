package studyguide.objects;

/** MVC model: stores state and business logic. */
public class CounterModel {
    private int value;

    public int incrementAndGet() {
        value++;
        return value;
    }
}

