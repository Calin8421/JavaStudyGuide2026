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
         * LOOK HERE:
         * AppConfig has a private constructor and exposes one instance through
         * AppConfig.getInstance().
         */
        AppConfig config1 = AppConfig.getInstance();
        AppConfig config2 = AppConfig.getInstance();

        System.out.println("config1.getAppName() = " + config1.getAppName());
        System.out.println("config1 == config2 reference comparison = " + (config1 == config2));
        System.out.println("Main idea: Singleton controls object creation so only one instance is used.");
    }

    private static void demonstrateFactory() {
        System.out.println("\n[2] FACTORY = method that decides which object to create");

        /*
         * LOOK HERE:
         * VehicleFactory.create(\"car\") returns a Vehicle, but hides whether it
         * created Car, Bicycle, or something else.
         */
        Vehicle created = VehicleFactory.create("car");

        System.out.println("VehicleFactory.create(\"car\") returned: " + created.description());
        System.out.println("Main idea: Factory centralizes object creation logic.");
    }

    private static void demonstrateLambdaAndStream() {
        System.out.println("\n[3] LAMBDA + STREAM = compact processing pipeline");

        List<String> names = Arrays.asList("ana", "bob", "carol");

        /*
         * LOOK HERE:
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

