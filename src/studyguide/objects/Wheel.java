package studyguide.objects;

/**
 * Composition helper class.
 *
 * Vehicles can HAVE wheels. This class lets the OOP demo show object fields
 * that are other objects, not just primitive values.
 */
public class Wheel {
    private final int sizeInInches;
    private final String type;

    public Wheel(int sizeInInches, String type) {
        this.sizeInInches = sizeInInches;
        this.type = type;
    }

    public int getSizeInInches() {
        return sizeInInches;
    }

    public String getType() {
        return type;
    }

    @Override
    public String toString() {
        return sizeInInches + " inch " + type + " wheel";
    }
}

