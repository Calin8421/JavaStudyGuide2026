package studyguide.guide;

import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

import studyguide.objects.Address;
import studyguide.objects.Person;

/** Demonstrates byte streams, char streams, serialization, and exceptions. */
public class IoSerializationDemo {
    public static void run() throws IOException, ClassNotFoundException {
        StudyPrinter.section("I/O STREAMS + SERIALIZATION + EXCEPTIONS");

        demonstrateByteStreams();
        demonstrateCharacterStreams();
        demonstrateSerialization();
        demonstrateExceptions();
    }

    private static void demonstrateByteStreams() throws IOException {
        System.out.println("\n[1] BYTE STREAMS = read/write raw binary data");

        File temp = Files.createTempFile("java-study-guide", ".bin").toFile();

        /*
         * DataOutputStream writes primitive values in binary form.
         */
        try (DataOutputStream out = new DataOutputStream(new FileOutputStream(temp))) {
            out.writeInt(42);
            out.writeUTF("byte stream");
        }

        /*
         * DataInputStream reads the values in the same order.
         */
        try (DataInputStream in = new DataInputStream(new FileInputStream(temp))) {
            System.out.println("Read int = " + in.readInt() + ", text = " + in.readUTF());
        }

        System.out.println("Main idea: byte streams are good for binary data.");
    }

    private static void demonstrateCharacterStreams() throws IOException {
        System.out.println("\n[2] CHARACTER STREAMS = read/write text characters");

        /*
         * InputStreamReader converts bytes into characters using UTF-8.
         * BufferedReader adds convenient readLine().
         */
        ByteArrayInputStream bytes = new ByteArrayInputStream("char stream\n".getBytes(StandardCharsets.UTF_8));
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(bytes, StandardCharsets.UTF_8))) {
            System.out.println("reader.readLine() returned: " + reader.readLine());
        }

        System.out.println("Main idea: readers/writers are better for text.");
    }

    private static void demonstrateSerialization() throws IOException, ClassNotFoundException {
        System.out.println("\n[3] SERIALIZATION = object to bytes, then bytes back to object");

        Person person = new Person(7, "Serialized", new Address("Bucharest", "Main"));
        ByteArrayOutputStream memory = new ByteArrayOutputStream();

        /*
         * ObjectOutputStream writes the whole Person object graph to bytes.
         */
        try (ObjectOutputStream out = new ObjectOutputStream(memory)) {
            out.writeObject(person);
        }

        /*
         * ObjectInputStream rebuilds the Person object from bytes.
         */
        try (ObjectInputStream in = new ObjectInputStream(new ByteArrayInputStream(memory.toByteArray()))) {
            Person restored = (Person) in.readObject();
            System.out.println("Restored object: " + restored);
        }

        System.out.println("Main idea: serialization stores/transmits objects.");
    }

    private static void demonstrateExceptions() {
        System.out.println("\n[4] EXCEPTIONS = handle abnormal situations");

        try {
            /*
             * parsePositiveInt throws IllegalArgumentException for invalid input.
             */
            parsePositiveInt("-5");
        } catch (IllegalArgumentException ex) {
            /*
             * catch receives the thrown exception object.
             */
            System.out.println("Caught exception message: " + ex.getMessage());
        }

        System.out.println("Main idea: throw signals a problem, catch handles it.");
    }

    private static int parsePositiveInt(String text) throws IllegalArgumentException {
        int value = Integer.parseInt(text);
        if (value <= 0) {
            throw new IllegalArgumentException("value must be positive");
        }
        return value;
    }
}

