package studyguide.objects;

/*
 * SWING MVC MODEL
 *
 * The model stores the data and business rules.
 * It does not know that Swing, buttons, labels, or windows exist.
 */
public class CounterModel {
    private int value;

    public int getValue() {
        return value;
    }

    public int incrementAndGet() {
        value++;
        return value;
    }

    public int decrementAndGet() {
        value--;
        return value;
    }

    public int resetAndGet() {
        value = 0;
        return value;
    }

    public String describeValue() {
        if (value > 0) {
            return "positive counter value";
        }
        if (value < 0) {
            return "negative counter value";
        }
        return "counter is exactly zero";
    }
}

