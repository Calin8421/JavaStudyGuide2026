package studyguide.guide;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import studyguide.objects.Address;
import studyguide.objects.Person;

/** Demonstrates Object methods, Cloneable, Comparable, deep copy, and shallow copy. */
public class ObjectMethodsDemo {
    public static void run() throws CloneNotSupportedException {
        StudyPrinter.section("OBJECT METHODS + CLONEABLE + COMPARABLE");

        demonstrateToStringEqualsHashCode();
        demonstrateCloneable();
        demonstrateShallowVersusDeepCopy();
        demonstrateComparable();
    }

    private static void demonstrateToStringEqualsHashCode() throws CloneNotSupportedException {
        System.out.println("\n[1] OBJECT METHODS = toString(), equals(), hashCode()");

        Person ada = new Person(1, "Ada", new Address("London", "A Street"));
        Person sameValues = ada.clone();

        /*
         * LOOK HERE:
         * println(ada) automatically calls ada.toString().
         */
        System.out.println("ada.toString() result: " + ada);

        /*
         * LOOK HERE:
         * equals() checks logical equality.
         * In Person.java it compares id, name, and address values.
         */
        System.out.println("ada.equals(sameValues) = " + ada.equals(sameValues));

        /*
         * LOOK HERE:
         * If equals() is true, hashCode() should also be equal.
         * This matters for HashMap/HashSet.
         */
        System.out.println("ada.hashCode() == sameValues.hashCode() = "
                + (ada.hashCode() == sameValues.hashCode()));
        System.out.println("Main idea: override Object methods for readable and correct objects.");
    }

    private static void demonstrateCloneable() throws CloneNotSupportedException {
        System.out.println("\n[2] CLONEABLE = object can create a copy of itself");

        Person original = new Person(1, "Ada", new Address("London", "A Street"));

        /*
         * LOOK HERE:
         * Person implements Cloneable and overrides clone().
         */
        Person copy = original.clone();

        System.out.println("original = " + original);
        System.out.println("copy     = " + copy);
        System.out.println("original == copy reference comparison = " + (original == copy));
        System.out.println("original.equals(copy) value comparison = " + original.equals(copy));
        System.out.println("Main idea: clone creates a different object that can hold same values.");
    }

    private static void demonstrateShallowVersusDeepCopy() throws CloneNotSupportedException {
        System.out.println("\n[3] SHALLOW COPY vs DEEP COPY");

        Person original = new Person(100, "Original", new Address("Bucharest", "Main Street"));

        /*
         * LOOK HERE:
         * Shallow copy creates a new Person, but reuses the same Address object.
         */
        Person shallow = original.shallowCloneForStudy();

        /*
         * LOOK HERE:
         * Deep copy creates a new Person and also creates a new Address object.
         */
        Person deep = original.clone();

        System.out.println("Before modification:");
        System.out.println("original = " + original);
        System.out.println("shallow  = " + shallow);
        System.out.println("deep     = " + deep);

        shallow.getAddress().setCity("Cluj");
        deep.getAddress().setCity("Iasi");

        System.out.println("After shallow address city -> Cluj and deep address city -> Iasi:");
        System.out.println("original = " + original + "   <- changed because shallow shares Address");
        System.out.println("shallow  = " + shallow + "   <- same Address as original");
        System.out.println("deep     = " + deep + "   <- separate Address object");
        System.out.println("original.getAddress() == shallow.getAddress() = "
                + (original.getAddress() == shallow.getAddress()));
        System.out.println("original.getAddress() == deep.getAddress() = "
                + (original.getAddress() == deep.getAddress()));
        System.out.println("Main idea: deep copy also copies nested mutable objects.");
    }

    private static void demonstrateComparable() {
        System.out.println("\n[4] COMPARABLE = natural sorting order");

        List<Person> people = new ArrayList<Person>();
        people.add(new Person(3, "Carol", new Address("Paris", "C Street")));
        people.add(new Person(2, "Bob", new Address("Rome", "B Street")));
        people.add(new Person(1, "Ada", new Address("London", "A Street")));

        /*
         * LOOK HERE:
         * Person implements Comparable<Person>.
         * Collections.sort(people) calls Person.compareTo(...)
         * and Person.compareTo sorts by id.
         */
        System.out.println("Before sort: " + people);
        Collections.sort(people);
        System.out.println("After sort by Person.compareTo(id): " + people);
        System.out.println("Main idea: Comparable defines the natural order of a class.");
    }
}

