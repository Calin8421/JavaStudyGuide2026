package studyguide.objects;

/*
 * FACTORY METHOD PATTERN
 *
 * Goal:
 * Put object creation logic in one place.
 *
 * Why:
 * The rest of the program should not need to know all constructor details.
 * It can simply ask for a "car" or "bike" and receive a Vehicle.
 */
public class VehicleFactory {
    /*
     * The return type is Vehicle, the parent class.
     * The real object can still be a Car or a Bicycle.
     *
     * This combines factory creation with polymorphism:
     * callers use Vehicle methods without depending on the exact child class.
     */
    public static Vehicle create(String type) {
        if ("car".equalsIgnoreCase(type)) {
            return new Car("FactoryCar", 4);
        }

        if ("bike".equalsIgnoreCase(type) || "bicycle".equalsIgnoreCase(type)) {
            return new Bicycle("FactoryBike");
        }

        throw new IllegalArgumentException("Unknown vehicle type: " + type);
    }
}

