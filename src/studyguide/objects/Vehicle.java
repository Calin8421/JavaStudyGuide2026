package studyguide.objects;

import java.util.Arrays;

/**
 * Abstract class: common base for concrete vehicle types.
 *
 * Inheritance:
 * - Car IS-A Vehicle.
 * - Bicycle IS-A Vehicle.
 *
 * Composition:
 * - Vehicle HAS wheels, represented by an array of Wheel objects.
 */
public abstract class Vehicle {
    private final String brand;
    private final Wheel[] wheels;

    public Vehicle(String brand, Wheel[] wheels) {
        this.brand = brand;
        this.wheels = wheels;
    }

    public String getBrand() {
        return brand;
    }

    public Wheel[] getWheels() {
        return wheels;
    }

    public String wheelSummary() {
        return Arrays.toString(wheels);
    }

    /** Abstract method: subclasses must decide how they move. */
    public abstract String move();

    /** Abstract method: subclasses must explain their own useful details. */
    public abstract String technicalDetails();

    public String description() {
        return getClass().getSimpleName() + "(" + brand + ")";
    }
}

