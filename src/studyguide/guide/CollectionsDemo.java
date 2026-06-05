package studyguide.guide;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import studyguide.objects.Address;
import studyguide.objects.Person;

/** Demonstrates List, Map, Iterator, Comparator, and Collections.sort. */
public class CollectionsDemo {
    public static void run() {
        StudyPrinter.section("COLLECTIONS + ITERATORS + ALGORITHMS");

        List<Person> people = createPeople();

        demonstrateList(people);
        demonstrateMap(people);
        demonstrateIterator(people);
        demonstrateSorting(people);
    }

    private static List<Person> createPeople() {
        List<Person> people = new ArrayList<Person>();
        people.add(new Person(2, "Bob", new Address()));
        people.add(new Person(1, "Ada", new Address()));
        people.add(new Person(3, "Carol", new Address()));
        return people;
    }

    private static void demonstrateList(List<Person> people) {
        System.out.println("\n[1] LIST = ordered collection that allows duplicates");

        /*
         * LOOK HERE:
         * ArrayList keeps insertion order.
         * We can access elements by index.
         */
        System.out.println("people list in insertion order: " + people);
        System.out.println("people.get(0) returns the first inserted object: " + people.get(0));
        System.out.println("Main idea: List is useful when order/index matters.");
    }

    private static void demonstrateMap(List<Person> people) {
        System.out.println("\n[2] MAP = key/value lookup table");

        /*
         * LOOK HERE:
         * HashMap stores values by key.
         * Here the key is person id, and the value is the Person object.
         */
        Map<Integer, Person> byId = new HashMap<Integer, Person>();
        for (Person person : people) {
            byId.put(person.getId(), person);
        }

        System.out.println("byId.get(1) returns the Person stored with key 1: " + byId.get(1));
        System.out.println("Main idea: Map is useful when fast lookup by key matters.");
    }

    private static void demonstrateIterator(List<Person> people) {
        System.out.println("\n[3] ITERATOR = object used to walk through a collection");

        /*
         * LOOK HERE:
         * iterator.hasNext() checks if another element exists.
         * iterator.next() returns the next element.
         */
        Iterator<Person> iterator = people.iterator();
        while (iterator.hasNext()) {
            Person person = iterator.next();
            System.out.println("Iterator returned: " + person.getName());
        }

        System.out.println("Main idea: Iterator is a standard way to traverse collections.");
    }

    private static void demonstrateSorting(List<Person> people) {
        System.out.println("\n[4] ALGORITHM = Collections.sort with Comparator");

        /*
         * LOOK HERE:
         * Comparator<Person> defines custom sorting logic.
         * This comparator sorts by person name alphabetically.
         */
        Collections.sort(people, new Comparator<Person>() {
            @Override
            public int compare(Person left, Person right) {
                return left.getName().compareTo(right.getName());
            }
        });

        System.out.println("After sorting by name: " + people);
        System.out.println("Main idea: algorithms operate on collections, often using Comparator rules.");
    }
}

