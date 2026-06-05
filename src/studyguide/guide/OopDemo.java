package studyguide.guide;

import studyguide.objects.Bicycle;
import studyguide.objects.Car;
import studyguide.objects.Vehicle;

/** Demonstrates inheritance, composition, and polymorphism in separate blocks. */
public class OopDemo {
    public static void run() {
        StudyPrinter.section("COMPOSITION + INHERITANCE + POLYMORPHISM");

        demonstrateInheritance();
        demonstrateComposition();
        demonstratePolymorphism();
    }

    private static void demonstrateInheritance() {
        System.out.println("\n[1] INHERITANCE = IS-A relationship");

        /*
         * Car extends Vehicle in Car.java.
         * That means Car IS-A Vehicle.
         */
        Car car = new Car("Dacia", 4);

        /*
         * Bicycle extends Vehicle in Bicycle.java.
         * That means Bicycle IS-A Vehicle.
         */
        Bicycle bicycle = new Bicycle("Pegas");

        /*
         * Because both classes inherit from Vehicle, Java allows us to store
         * Car and Bicycle objects inside Vehicle variables.
         */
        Vehicle vehicle1 = car;
        Vehicle vehicle2 = bicycle;

        System.out.println("Car object stored in Vehicle variable: " + vehicle1.description());
        System.out.println("Bicycle object stored in Vehicle variable: " + vehicle2.description());
        System.out.println("Main idea: child class object can be treated as parent class type.");
    }

    private static void demonstrateComposition() {
        System.out.println("\n[2] COMPOSITION = HAS-A relationship");

        /*
         * Car has an Engine field inside Car.java:
         *
         *     private final Engine engine;
         *
         * This is composition. Engine is not a parent class of Car.
         * It is an object contained inside the Car object.
         */
        Car car = new Car("Dacia", 4);

        /*
         * Vehicle has a Wheel[] field inside Vehicle.java:
         *
         *     private final Wheel[] wheels;
         *
         * So a Vehicle HAS wheels.
         */
        System.out.println("Car contains Engine and Wheel objects: " + car.technicalDetails());
        System.out.println("Main idea: one class stores another class as a field.");
    }

    private static void demonstratePolymorphism() {
        System.out.println("\n[3] POLYMORPHISM = same parent type, different child behavior");

        /*
         * This array type is Vehicle[], but it contains different real objects:
         * one Car and one Bicycle.
         */
        Vehicle[] vehicles = {
                new Car("Dacia", 4),
                new Bicycle("Pegas")
        };

        for (Vehicle vehicle : vehicles) {
            /*
             * The variable type is Vehicle, but Java calls the overridden method
             * from the actual runtime object.
             *
             * If the object is Car, vehicle.move() calls Car.move().
             * If the object is Bicycle, vehicle.move() calls Bicycle.move().
             */
            System.out.println("\nVehicle variable currently holds: " + vehicle.description());
            System.out.println("Calling vehicle.move(): " + vehicle.move());
            System.out.println("Calling vehicle.technicalDetails(): " + vehicle.technicalDetails());
        }

        System.out.println("Main idea: same method call, different behavior depending on the real object.");
    }
}

