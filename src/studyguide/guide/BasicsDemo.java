package studyguide.guide;

import java.util.Arrays;

import studyguide.objects.Person;

/** Demonstrates constructors, getters/setters, and arrays in separated blocks. */
public class BasicsDemo {
    public static void run() {
        StudyPrinter.section("CONSTRUCTORS + GETTERS/SETTERS + ARRAYS");

        demonstrateConstructors();
        demonstrateGettersAndSetters();
        demonstrateArrays();
    }

    private static void demonstrateConstructors() {
        System.out.println("\n[1] CONSTRUCTOR = code that runs when an object is created");

        /*
         * LOOK HERE:
         * new Person() calls the default constructor from Person.java.
         * A constructor creates and initializes a new object.
         */
        Person defaultPerson = new Person();

        /*
         * LOOK HERE:
         * new Person(id, name, address) calls the constructor with parameters.
         */
        Person parameterPerson = new Person(1, "Ada", new studyguide.objects.Address("London", "A Street"));

        System.out.println("Default constructor created: " + defaultPerson);
        System.out.println("Parameterized constructor created: " + parameterPerson);
        System.out.println("Main idea: constructors prepare objects for use.");
    }

    private static void demonstrateGettersAndSetters() {
        System.out.println("\n[2] GETTERS / SETTERS = controlled access to private fields");

        Person person = new Person();

        /*
         * LOOK HERE:
         * name is private inside Person.java, so outside code cannot access it
         * directly. We use setName() to change it and getName() to read it.
         */
        person.setName("Default Constructor Demo");

        System.out.println("After person.setName(...), person.getName() returns: " + person.getName());
        System.out.println("Main idea: fields stay private, methods control access.");
    }

    private static void demonstrateArrays() {
        System.out.println("\n[3] ARRAYS = fixed-size containers");

        /*
         * LOOK HERE:
         * int[] is a one-dimensional array.
         * Indexes start from 0, so oneDimensional[0] is the first value.
         */
        int[] oneDimensional = { 10, 20, 30 };

        /*
         * LOOK HERE:
         * int[][] is a two-dimensional array / matrix.
         * matrix[1][2] means row index 1, column index 2.
         */
        int[][] matrix = {
                { 1, 2, 3 },
                { 4, 5, 6 }
        };

        System.out.println("oneDimensional = " + Arrays.toString(oneDimensional));
        System.out.println("oneDimensional.length = " + oneDimensional.length);
        System.out.println("oneDimensional[0] = " + oneDimensional[0]);
        System.out.println("matrix[1][2] = " + matrix[1][2]);
        System.out.println("Main idea: arrays store multiple values of the same type.");
    }
}

