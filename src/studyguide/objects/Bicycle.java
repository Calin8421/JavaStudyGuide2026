package studyguide.objects;

/** Bicycle IS-A Vehicle, with a different move implementation. */
public class Bicycle extends Vehicle {
    public Bicycle(String brand) {
        super(brand, new Wheel[] {
                new Wheel(28, "front"),
                new Wheel(28, "rear")
        });
    }

    @Override
    public String move() {
        return "moves when the rider pedals and turns two wheels";
    }

    @Override
    public String technicalDetails() {
        return "engine=none, wheels=" + wheelSummary();
    }
}

