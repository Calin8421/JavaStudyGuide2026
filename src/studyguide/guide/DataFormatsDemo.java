package studyguide.guide;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.StringWriter;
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
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.w3c.dom.Document;
import org.w3c.dom.Element;

import studyguide.objects.Address;
import studyguide.objects.Person;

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
         * Pattern.compile("[\\w.]+@[\\w.]+") creates a reusable email pattern.
         * matcher.find() searches inside a larger text.
         * for more info on regex go here -> https://regexr.com/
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

        /*
         * XML stores data with named tags.
         *
         * <person> is the root element.
         * id="1" is an attribute: small metadata stored inside the start tag.
         * <name>, <city>, and <skill> are child elements.
         *
         * XML is stricter than JSON:
         * - every opening tag must have a closing tag
         * - tags are case-sensitive
         * - the document must have one root element
         */
        String xml =
                "<person id=\"1\">" +
                "  <name>Ada</name>" +
                "  <address><city>Bucharest</city></address>" +
                "  <skills><skill>Java</skill><skill>SQL</skill></skills>" +
                "</person>";

        /*
         * DocumentBuilder parses XML text into a DOM Document.
         *
         * DOM means Document Object Model:
         * Java turns the XML text into objects that look like a tree.
         *
         * person
         *   name
         *   address
         *     city
         *   skills
         *     skill
         *     skill
         */
        Document document = DocumentBuilderFactory.newInstance()
                .newDocumentBuilder()
                .parse(new ByteArrayInputStream(xml.getBytes(StandardCharsets.UTF_8)));

        Element root = document.getDocumentElement();
        String idAttribute = root.getAttribute("id");
        String name = document.getElementsByTagName("name").item(0).getTextContent();
        String city = document.getElementsByTagName("city").item(0).getTextContent();
        String firstSkill = document.getElementsByTagName("skill").item(0).getTextContent();
        String secondSkill = document.getElementsByTagName("skill").item(1).getTextContent();

        System.out.println("Root tag name = " + root.getTagName());
        System.out.println("Attribute id from <person id=\"1\"> = " + idAttribute);
        System.out.println("Child tag <name> value = " + name);
        System.out.println("Nested tag <address><city> value = " + city);
        System.out.println("Repeated <skill> tags = " + firstSkill + ", " + secondSkill);

        demonstrateObjectToXml();

        System.out.println("Main idea: XML is parsed into a tree, then Java reads attributes and tag values from that tree.");
    }

    private static void demonstrateObjectToXml() throws Exception {
        System.out.println("\n[2.1] OBJECT -> XML -> OBJECT");

        /*
         * LOOK HERE:
         * This is a real Java object with a nested Address object.
         *
         * Person HAS-A Address, so when we convert Person to XML, the address
         * becomes a nested XML element inside <person>.
         */
        Person original = new Person(10, "Maria", new Address("Cluj", "Central Street"));
        String xmlFromObject = personToXml(original);

        System.out.println("Original Java object: " + original);
        System.out.println("Same object encoded as XML: " + xmlFromObject);

        /*
         * This reverses the process:
         * read XML tags/attributes and call the Person/Address constructors.
         */
        Person restored = personFromXml(xmlFromObject);
        System.out.println("Restored Java object after reading XML: " + restored);
        System.out.println("original.equals(restored) after XML round trip = " + original.equals(restored));
    }

    private static String personToXml(Person person) throws Exception {
        /*
         * Build the XML with DOM instead of string concatenation.
         * This is safer because createTextNode(...) handles special characters
         * like <, >, and & inside normal text values.
         */
        Document document = DocumentBuilderFactory.newInstance()
                .newDocumentBuilder()
                .newDocument();

        Element personElement = document.createElement("person");
        personElement.setAttribute("id", String.valueOf(person.getId()));
        document.appendChild(personElement);

        Element nameElement = document.createElement("name");
        nameElement.appendChild(document.createTextNode(person.getName()));
        personElement.appendChild(nameElement);

        Element addressElement = document.createElement("address");
        personElement.appendChild(addressElement);

        Element cityElement = document.createElement("city");
        cityElement.appendChild(document.createTextNode(person.getAddress().getCity()));
        addressElement.appendChild(cityElement);

        Element streetElement = document.createElement("street");
        streetElement.appendChild(document.createTextNode(person.getAddress().getStreet()));
        addressElement.appendChild(streetElement);

        Transformer transformer = TransformerFactory.newInstance().newTransformer();
        transformer.setOutputProperty(OutputKeys.OMIT_XML_DECLARATION, "yes");
        transformer.setOutputProperty(OutputKeys.INDENT, "no");

        StringWriter writer = new StringWriter();
        transformer.transform(new DOMSource(document), new StreamResult(writer));
        return writer.toString();
    }

    private static Person personFromXml(String xml) throws Exception {
        Document document = DocumentBuilderFactory.newInstance()
                .newDocumentBuilder()
                .parse(new ByteArrayInputStream(xml.getBytes(StandardCharsets.UTF_8)));

        Element personElement = document.getDocumentElement();
        int id = Integer.parseInt(personElement.getAttribute("id"));
        String name = document.getElementsByTagName("name").item(0).getTextContent();
        String city = document.getElementsByTagName("city").item(0).getTextContent();
        String street = document.getElementsByTagName("street").item(0).getTextContent();

        return new Person(id, name, new Address(city, street));
    }

    private static void demonstrateJsonIdea() {
        System.out.println("\n[3] JSON = object-like text format");

        /*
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
         * Old I/O usually reads/writes directly with streams.
         *
         * NIO uses two important ideas:
         * 1. Channel = connection to a file/socket, similar to a pipe.
         * 2. Buffer = memory area where bytes are placed before reading/writing.
         *
         * ByteBuffer.wrap(data) creates a buffer that already contains bytes.
         * channel.write(...) copies bytes from the buffer into the file.
         */
        ByteBuffer writeBuffer = ByteBuffer.wrap(data);
        try (FileChannel writeChannel = new FileOutputStream(temp).getChannel()) {
            System.out.println("Before write: writeBuffer position = " + writeBuffer.position()
                    + ", limit = " + writeBuffer.limit());
            writeChannel.write(writeBuffer);
            System.out.println("After write:  writeBuffer position = " + writeBuffer.position()
                    + ", limit = " + writeBuffer.limit());
        }

        /*
         * ByteBuffer.allocate(64) creates empty memory space for reading.
         *
         * channel.read(buffer) fills the buffer with bytes from the file.
         * After reading, the buffer is in WRITE MODE:
         * - position is after the bytes that were inserted
         * - limit is still the full capacity
         *
         * buffer.flip() switches the buffer to READ MODE:
         * - limit becomes the old position
         * - position goes back to 0
         *
         * Without flip(), decoding would read from the wrong place.
         */
        ByteBuffer readBuffer = ByteBuffer.allocate(64);
        try (FileChannel readChannel = new FileInputStream(temp).getChannel()) {
            System.out.println("Empty readBuffer before channel.read(): position = " + readBuffer.position()
                    + ", limit = " + readBuffer.limit());
            int bytesRead = readChannel.read(readBuffer);
            System.out.println("channel.read(readBuffer) copied bytes from file into memory: " + bytesRead);
            System.out.println("After read, before flip: position = " + readBuffer.position()
                    + ", limit = " + readBuffer.limit());
        }
        readBuffer.flip();
        System.out.println("After flip, ready to decode: position = " + readBuffer.position()
                + ", limit = " + readBuffer.limit());

        System.out.println("FileChannel read text = " + StandardCharsets.UTF_8.decode(readBuffer).toString());
        System.out.println("Temporary NIO demo file path = " + temp.getAbsolutePath());
        System.out.println("Main idea: NIO separates the data source Channel from the memory Buffer.");
    }

    private static void demonstrateJdbcShapeOnly() {
        System.out.println("\n[5] JDBC = database access shape");

        /*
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
