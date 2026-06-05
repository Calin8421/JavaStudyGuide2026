package studyguide.guide;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.xml.parsers.DocumentBuilderFactory;

import org.w3c.dom.Document;

/** Demonstrates JDBC shape, XML, JSON idea, RegEx, and NIO. */
public class DataFormatsDemo {
    public static void run() throws Exception {
        StudyPrinter.section("JDBC + XML + JSON + REGEX + NIO");

        demonstrateRegex();
        demonstrateXml();
        demonstrateJsonIdea();
        demonstrateNio();
        demonstrateJdbcShapeOnly();
    }

    private static void demonstrateRegex() {
        System.out.println("\n[1] REGEX = pattern matching text");

        /*
         * LOOK HERE:
         * Pattern.compile("[\\w.]+@[\\w.]+") creates a reusable email pattern.
         * matcher.find() searches inside a larger text.
         */
        Pattern emailPattern = Pattern.compile("[\\w.]+@[\\w.]+");
        Matcher matcher = emailPattern.matcher("Contact: student@example.com");
        if (matcher.find()) {
            System.out.println("Regex found email: " + matcher.group());
        }

        System.out.println("Main idea: RegEx extracts/validates text patterns.");
    }

    private static void demonstrateXml() throws Exception {
        System.out.println("\n[2] XML = structured document with tags");

        String xml = "<person><name>Ada</name></person>";

        /*
         * LOOK HERE:
         * DocumentBuilder parses XML into a DOM Document.
         * getElementsByTagName(\"name\") finds the <name> tag.
         */
        Document document = DocumentBuilderFactory.newInstance()
                .newDocumentBuilder()
                .parse(new ByteArrayInputStream(xml.getBytes(StandardCharsets.UTF_8)));

        System.out.println("XML <name> value = " + document.getElementsByTagName("name").item(0).getTextContent());
        System.out.println("Main idea: XML parsers read tag-based structured data.");
    }

    private static void demonstrateJsonIdea() {
        System.out.println("\n[3] JSON = object-like text format");

        /*
         * LOOK HERE:
         * Real projects use Jackson/JSON.org.
         * This dependency-free demo builds a tiny JSON string manually.
         */
        Map<String, Object> jsonLike = new HashMap<String, Object>();
        jsonLike.put("id", 1);
        jsonLike.put("name", "Ada");

        String encoded = "{\"id\":" + jsonLike.get("id") + ",\"name\":\"" + jsonLike.get("name") + "\"}";
        System.out.println("Manual JSON text = " + encoded);
        System.out.println("Main idea: JSON is commonly used for APIs/config/data exchange.");
    }

    private static void demonstrateNio() throws IOException {
        System.out.println("\n[4] NIO = buffers and channels");

        File temp = Files.createTempFile("java-nio-study", ".txt").toFile();
        byte[] data = "NIO channel example".getBytes(StandardCharsets.UTF_8);

        /*
         * LOOK HERE:
         * FileChannel writes bytes from a ByteBuffer.
         */
        try (FileChannel channel = new FileOutputStream(temp).getChannel()) {
            channel.write(ByteBuffer.wrap(data));
        }

        ByteBuffer buffer = ByteBuffer.allocate(64);
        try (FileChannel channel = new FileInputStream(temp).getChannel()) {
            channel.read(buffer);
        }
        buffer.flip();

        System.out.println("FileChannel read text = " + StandardCharsets.UTF_8.decode(buffer).toString());
        System.out.println("Main idea: NIO is useful for efficient/scalable I/O.");
    }

    private static void demonstrateJdbcShapeOnly() {
        System.out.println("\n[5] JDBC = database access shape");

        /*
         * LOOK HERE:
         * This project does not execute jdbcDemoNotExecuted() because SQLite needs
         * an external driver jar. The method below shows the correct structure:
         * Connection -> PreparedStatement -> executeUpdate().
         */
        System.out.println("See jdbcDemoNotExecuted() in DataFormatsDemo.java for Connection/PreparedStatement shape.");
        System.out.println("Main idea: JDBC uses SQL through Java objects.");
    }

    private static void jdbcDemoNotExecuted() throws Exception {
        try (Connection connection = DriverManager.getConnection("jdbc:sqlite:study.db");
             PreparedStatement statement = connection.prepareStatement("insert into person(id, name) values (?, ?)")) {
            statement.setInt(1, 1);
            statement.setString(2, "Ada");
            statement.executeUpdate();
        }
    }
}

