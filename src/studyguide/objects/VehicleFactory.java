package studyguide.objects;

/** Factory method class: hides object creation decisions behind create(). */
public class VehicleFactory {
    public static Vehicle create(String type) {
        if ("bike".equalsIgnoreCase(type)) {
            return new Bicycle("FactoryBike");
        }
        return new Car("FactoryCar", 4);
    }
}

