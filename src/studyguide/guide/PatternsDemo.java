package studyguide.guide;

import java.util.Arrays;
import java.util.List;

import studyguide.objects.AppConfig;
import studyguide.objects.Vehicle;
import studyguide.objects.VehicleFactory;

/** Demonstrates Singleton, Factory Method, streams, and lambda expressions. */
public class PatternsDemo {
    public static void run() {
        StudyPrinter.section("DESIGN PATTERNS + LAMBDAS + STREAM API");

        demonstrateSingleton();
        demonstrateFactory();
        demonstrateLambdaAndStream();
    }

    private static void demonstrateSingleton() {
        System.out.println("\n[1] SINGLETON = one shared instance");

        /*
         * We are NOT writing:
         *     new AppConfig()
         *
         * That would not compile because AppConfig's constructor is private.
         * The only allowed way to get the object is AppConfig.getInstance().
         */
        AppConfig config1 = AppConfig.getInstance();
        AppConfig config2 = AppConfig.getInstance();

        System.out.println("First call:  config1 = AppConfig.getInstance()");
        System.out.println("Second call: config2 = AppConfig.getInstance()");
        System.out.println("config1 app name/version = " + config1.getAppName() + " " + config1.getVersion());
        System.out.println("config2 app name/version = " + config2.getAppName() + " " + config2.getVersion());
        System.out.println("config1 memory identity = " + System.identityHashCode(config1));
        System.out.println("config2 memory identity = " + System.identityHashCode(config2));
        System.out.println("Are config1 and config2 the same object reference? " + (config1 == config2));
        System.out.println("Main idea: Singleton prevents many copies of an object that should be shared globally.");
    }

    private static void demonstrateFactory() {
        System.out.println("\n[2] FACTORY = method that decides which object to create");

        /*
         * The demo asks the factory for a type by text: "car" or "bike".
         *
         * This code does not call:
         *     new Car(...)
         *     new Bicycle(...)
         *
         * VehicleFactory.create(...) chooses the correct concrete class.
         */
        Vehicle car = VehicleFactory.create("car");
        Vehicle bike = VehicleFactory.create("bike");

        System.out.println("Asked factory for \"car\". It returned class: " + car.getClass().getSimpleName());
        System.out.println("Car object description: " + car.description());
        System.out.println("Car polymorphic move(): " + car.move());

        System.out.println("Asked factory for \"bike\". It returned class: " + bike.getClass().getSimpleName());
        System.out.println("Bike object description: " + bike.description());
        System.out.println("Bike polymorphic move(): " + bike.move());

        System.out.println("Main idea: Factory hides constructor details and returns the right child object as a Vehicle.");
    }

    private static void demonstrateLambdaAndStream() {
        System.out.println("\n[3] LAMBDA + STREAM = compact processing pipeline");

        List<String> names = Arrays.asList("ana", "bob", "carol");

        /*
         * name -> name.toUpperCase() is a lambda expression.
         * stream().map(...).filter(...).forEach(...) is a Stream API pipeline.
         */
        names.stream()
                .map(name -> name.toUpperCase())
                .filter(name -> name.length() >= 3)
                .forEach(name -> System.out.println("Stream kept uppercase name: " + name));

        System.out.println("Main idea: streams process collections declaratively.");
    }
}
