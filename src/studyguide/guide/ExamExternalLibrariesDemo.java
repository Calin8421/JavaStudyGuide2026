package studyguide.guide;

import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

/**
 * Exam demo for SQLite, MongoDB-style storage, and JavaFX-style GUI requirements.
 *
 * The generated files compile with the standard JDK. SQLite still needs an
 * SQLite JDBC driver at runtime, but the java.sql code compiles. MongoDB and
 * JavaFX are represented with standard-JDK equivalents so the templates compile
 * on this machine without downloading external libraries.
 */
public class ExamExternalLibrariesDemo {
    public static void run() throws IOException {
        StudyPrinter.section("EXAM SUBJECT: SQLite + MongoDB + JavaFX-style templates");

        File templateFolder = new File("generated-data/templates");
        if (!templateFolder.exists()) {
            templateFolder.mkdirs();
        }
        deleteOldTemplates(templateFolder);

        File sqlite = new File(templateFolder, "SQLiteRepositoryTemplate.java");
        File mongo = new File(templateFolder, "MongoRepositoryTemplate.java");
        File javaFxStyle = new File(templateFolder, "JavaFxStyleReportAppTemplate.java");

        write(sqlite, sqliteTemplate());
        write(mongo, mongoTemplate());
        write(javaFxStyle, javaFxStyleTemplate());

        System.out.println("SQLite template written to: " + sqlite.getAbsolutePath());
        System.out.println("MongoDB-style template written to: " + mongo.getAbsolutePath());
        System.out.println("JavaFX-style Swing load/export template written to: " + javaFxStyle.getAbsolutePath());
        System.out.println("These templates compile with the standard JDK. SQLite needs sqlite-jdbc only when you run it.");
    }

    private static void write(File file, String content) throws IOException {
        try (BufferedWriter writer = Files.newBufferedWriter(file.toPath(), StandardCharsets.UTF_8)) {
            writer.write(content);
        }
    }

    private static void deleteOldTemplates(File templateFolder) {
        File[] oldFiles = templateFolder.listFiles((dir, name) -> name.endsWith(".java"));
        if (oldFiles == null) {
            return;
        }
        for (File oldFile : oldFiles) {
            oldFile.delete();
        }
    }

    private static String sqliteTemplate() {
        return ""
                + "// Compiles with the standard JDK because java.sql is built in.\n"
                + "// Runtime note: jdbc:sqlite needs sqlite-jdbc.jar when you actually run this file.\n"
                + "import java.sql.Connection;\n"
                + "import java.sql.DriverManager;\n"
                + "import java.sql.PreparedStatement;\n"
                + "import java.sql.ResultSet;\n"
                + "import java.sql.Statement;\n\n"
                + "public class SQLiteRepositoryTemplate {\n"
                + "    public static void main(String[] args) throws Exception {\n"
                + "        try (Connection c = DriverManager.getConnection(\"jdbc:sqlite:exam.db\")) {\n"
                + "            try (Statement st = c.createStatement()) {\n"
                + "                st.executeUpdate(\"create table if not exists masini(id text primary key, marca text, pretZi real)\");\n"
                + "            }\n"
                + "            try (PreparedStatement ps = c.prepareStatement(\"insert or replace into masini values(?,?,?)\")) {\n"
                + "                ps.setString(1, \"M04\");\n"
                + "                ps.setString(2, \"BMW\");\n"
                + "                ps.setDouble(3, 120.0);\n"
                + "                ps.executeUpdate();\n"
                + "            }\n"
                + "            try (ResultSet rs = c.createStatement().executeQuery(\"select * from masini\")) {\n"
                + "                while (rs.next()) {\n"
                + "                    System.out.println(rs.getString(\"id\") + \";\" + rs.getString(\"marca\") + \";\" + rs.getDouble(\"pretZi\"));\n"
                + "                }\n"
                + "            }\n"
                + "        }\n"
                + "    }\n"
                + "}\n";
    }

    private static String mongoTemplate() {
        return ""
                + "// Standard-JDK NoSQL-style template.\n"
                + "// In a real MongoDB version, each Map would become a MongoDB Document.\n"
                + "import java.util.ArrayList;\n"
                + "import java.util.LinkedHashMap;\n"
                + "import java.util.List;\n"
                + "import java.util.Map;\n\n"
                + "public class MongoRepositoryTemplate {\n"
                + "    public static void main(String[] args) {\n"
                + "        List<Map<String, Object>> masini = new ArrayList<Map<String, Object>>();\n"
                + "        Map<String, Object> m04 = new LinkedHashMap<String, Object>();\n"
                + "        m04.put(\"id\", \"M04\");\n"
                + "        m04.put(\"marca\", \"BMW\");\n"
                + "        m04.put(\"pretZi\", 120.0);\n"
                + "        masini.add(m04);\n\n"
                + "        for (Map<String, Object> document : masini) {\n"
                + "            System.out.println(toJsonLikeString(document));\n"
                + "        }\n"
                + "    }\n\n"
                + "    private static String toJsonLikeString(Map<String, Object> document) {\n"
                + "        StringBuilder sb = new StringBuilder(\"{\");\n"
                + "        boolean first = true;\n"
                + "        for (Map.Entry<String, Object> entry : document.entrySet()) {\n"
                + "            if (!first) {\n"
                + "                sb.append(\", \");\n"
                + "            }\n"
                + "            first = false;\n"
                + "            sb.append('\"').append(entry.getKey()).append('\"').append(':');\n"
                + "            Object value = entry.getValue();\n"
                + "            if (value instanceof Number) {\n"
                + "                sb.append(value);\n"
                + "            } else {\n"
                + "                sb.append('\"').append(value).append('\"');\n"
                + "            }\n"
                + "        }\n"
                + "        return sb.append('}').toString();\n"
                + "    }\n"
                + "}\n";
    }

    private static String javaFxStyleTemplate() {
        return ""
                + "// Standard-JDK GUI template using Swing.\n"
                + "// It demonstrates the same exam actions as JavaFX: incarcare fisier + export raport.\n"
                + "import java.awt.BorderLayout;\n"
                + "import java.awt.Panel;\n"
                + "import java.io.File;\n"
                + "import java.nio.charset.StandardCharsets;\n"
                + "import java.nio.file.Files;\n"
                + "import javax.swing.JButton;\n"
                + "import javax.swing.JFileChooser;\n"
                + "import javax.swing.JFrame;\n"
                + "import javax.swing.JScrollPane;\n"
                + "import javax.swing.JTextArea;\n"
                + "import javax.swing.SwingUtilities;\n\n"
                + "public class JavaFxStyleReportAppTemplate extends JFrame {\n"
                + "    private static final long serialVersionUID = 1L;\n"
                + "    private final JTextArea output = new JTextArea();\n\n"
                + "    public JavaFxStyleReportAppTemplate() {\n"
                + "        super(\"Load / Export Report Demo\");\n"
                + "        JButton load = new JButton(\"Incarcare fisier\");\n"
                + "        JButton export = new JButton(\"Export raport\");\n"
                + "        load.addActionListener(e -> loadFile());\n"
                + "        export.addActionListener(e -> exportReport());\n"
                + "        Panel buttons = new Panel();\n"
                + "        buttons.add(load);\n"
                + "        buttons.add(export);\n"
                + "        add(buttons, BorderLayout.NORTH);\n"
                + "        add(new JScrollPane(output), BorderLayout.CENTER);\n"
                + "        setSize(600, 400);\n"
                + "        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);\n"
                + "    }\n\n"
                + "    public static void main(String[] args) {\n"
                + "        SwingUtilities.invokeLater(() -> new JavaFxStyleReportAppTemplate().setVisible(true));\n"
                + "    }\n\n"
                + "    private void loadFile() {\n"
                + "        try {\n"
                + "            JFileChooser chooser = new JFileChooser();\n"
                + "            if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {\n"
                + "                File file = chooser.getSelectedFile();\n"
                + "                output.setText(new String(Files.readAllBytes(file.toPath()), StandardCharsets.UTF_8));\n"
                + "            }\n"
                + "        } catch (Exception ex) {\n"
                + "            output.setText(ex.getMessage());\n"
                + "        }\n"
                + "    }\n\n"
                + "    private void exportReport() {\n"
                + "        try {\n"
                + "            JFileChooser chooser = new JFileChooser();\n"
                + "            if (chooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {\n"
                + "                File file = chooser.getSelectedFile();\n"
                + "                Files.write(file.toPath(), output.getText().getBytes(StandardCharsets.UTF_8));\n"
                + "            }\n"
                + "        } catch (Exception ex) {\n"
                + "            output.setText(ex.getMessage());\n"
                + "        }\n"
                + "    }\n"
                + "}\n";
    }
}
