package studyguide.objects;

/** Car IS-A Vehicle, so this is inheritance. */
public class Car extends Vehicle {
    private final int doors;
    private final Engine engine; // Composition: Car HAS-A Engine.

    public Car(String brand, int doors) {
        super(brand, new Wheel[] {
                new Wheel(17, "front-left"),
                new Wheel(17, "front-right"),
                new Wheel(17, "rear-left"),
                new Wheel(17, "rear-right")
        });
        this.doors = doors;
        this.engine = new Engine("gasoline", 130);
    }

    @Override
    public String move() {
        return "drives by starting the engine and rotating four wheels";
    }

    @Override
    public String technicalDetails() {
        return "doors=" + doors + ", engine=" + engine + ", wheels=" + wheelSummary();
    }
}

