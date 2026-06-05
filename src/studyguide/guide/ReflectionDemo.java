package studyguide.guide;

import java.lang.reflect.Field;

import studyguide.objects.Address;
import studyguide.objects.AnnotatedService;
import studyguide.objects.Box;
import studyguide.objects.ExamTopic;
import studyguide.objects.Person;

/** Demonstrates generics, reflection, annotations, and meta-annotations. */
public class ReflectionDemo {
    public static void run() throws IllegalAccessException {
        StudyPrinter.section("GENERICS + REFLECTION + ANNOTATIONS");

        demonstrateGenerics();
        demonstrateReflection();
        demonstrateAnnotations();
    }

    private static void demonstrateGenerics() {
        System.out.println("\n[1] GENERICS = type-safe reusable classes");

        /*
         * LOOK HERE:
         * Box<T> is generic. Here T becomes Person.
         * That means box.getValue() returns a Person without casting.
         */
        Box<Person> box = new Box<Person>(new Person(10, "Generic Ada", new Address()));

        Person value = box.getValue();
        System.out.println("Box<Person> contains: " + value);
        System.out.println("Main idea: generics let one class work with many types safely.");
    }

    private static void demonstrateReflection() throws IllegalAccessException {
        System.out.println("\n[2] REFLECTION = inspect classes/fields at runtime");

        Person person = new Person(10, "Reflective Ada", new Address("Rome", "R Street"));

        /*
         * LOOK HERE:
         * getDeclaredFields() returns metadata about Person's fields.
         * setAccessible(true) lets this demo read private fields for study.
         */
        for (Field field : person.getClass().getDeclaredFields()) {
            field.setAccessible(true);
            System.out.println("Field name = " + field.getName() + ", runtime value = " + field.get(person));
        }

        System.out.println("Main idea: reflection lets code inspect other code while running.");
    }

    private static void demonstrateAnnotations() {
        System.out.println("\n[3] ANNOTATIONS = metadata attached to code");

        /*
         * LOOK HERE:
         * AnnotatedService has @ExamTopic("Reflection and annotations").
         * ExamTopic itself uses meta-annotations @Retention and @Target.
         */
        if (AnnotatedService.class.isAnnotationPresent(ExamTopic.class)) {
            ExamTopic topic = AnnotatedService.class.getAnnotation(ExamTopic.class);
            System.out.println("Found @ExamTopic on AnnotatedService; value = " + topic.value());
        }

        System.out.println("Main idea: annotations store metadata that tools/reflection can read.");
    }
}

