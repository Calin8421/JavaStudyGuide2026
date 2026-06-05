package studyguide.objects;

/**
 * Composition helper class.
 *
 * A Car HAS-A Engine. Engine is not a parent of Car; it is a separate object
 * stored inside Car as a field.
 */
public class Engine {
    private final String fuelType;
    private final int horsePower;

    public Engine(String fuelType, int horsePower) {
        this.fuelType = fuelType;
        this.horsePower = horsePower;
    }

    public String getFuelType() {
        return fuelType;
    }

    public int getHorsePower() {
        return horsePower;
    }

    @Override
    public String toString() {
        return fuelType + " engine, " + horsePower + " HP";
    }
}

