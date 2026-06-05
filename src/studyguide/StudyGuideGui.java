package studyguide;

import java.awt.BorderLayout;
import java.awt.Desktop;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

/**
 * GUI launcher for the study guide.
 *
 * This class is separate from Main:
 * - Main runs all console demos.
 * - StudyGuideGui gives buttons for running demos and opening the source code.
 */
public class StudyGuideGui extends JFrame {
    private static final long serialVersionUID = 1L;

    private final File projectRoot;

    private StudyGuideGui() {
        super("Java Study Guide Launcher");
        this.projectRoot = new File(System.getProperty("user.dir"));

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(760, 520));
        setLayout(new BorderLayout(10, 10));

        add(createHeader(), BorderLayout.NORTH);
        add(createDemoList(), BorderLayout.CENTER);
        add(createFooter(), BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new StudyGuideGui().setVisible(true);
            }
        });
    }

    private JPanel createHeader() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(12, 12, 0, 12));

        JLabel title = new JLabel("Java Study Guide");
        title.setHorizontalAlignment(SwingConstants.LEFT);

        JButton runAllButton = new JButton("Run all demos in CMD");
        runAllButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                runAllDemosInCmd();
            }
        });

        panel.add(title, BorderLayout.CENTER);
        panel.add(runAllButton, BorderLayout.EAST);
        return panel;
    }

    private JScrollPane createDemoList() {
        JPanel list = new JPanel(new GridLayout(0, 1, 6, 6));
        list.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        addDemoRow(list, "Object methods, Cloneable, Comparable",
                "object-methods",
                "src/studyguide/guide/ObjectMethodsDemo.java",
                "src/studyguide/objects/Person.java");
        addDemoRow(list, "Constructors, getters/setters, arrays",
                "basics",
                "src/studyguide/guide/BasicsDemo.java",
                "src/studyguide/objects/Person.java");
        addDemoRow(list, "Composition, inheritance, polymorphism",
                "oop",
                "src/studyguide/guide/OopDemo.java",
                "src/studyguide/objects/Vehicle.java");
        addDemoRow(list, "Interfaces, abstract classes, immutable objects",
                "interfaces",
                "src/studyguide/guide/InterfacesDemo.java",
                "src/studyguide/objects/ImmutableMoney.java");
        addDemoRow(list, "I/O streams, serialization, exceptions",
                "io",
                "src/studyguide/guide/IoSerializationDemo.java",
                "src/studyguide/objects/Person.java");
        addDemoRow(list, "Generics, reflection, annotations",
                "reflection",
                "src/studyguide/guide/ReflectionDemo.java",
                "src/studyguide/objects/Box.java");
        addDemoRow(list, "Collections, iterators, algorithms",
                "collections",
                "src/studyguide/guide/CollectionsDemo.java",
                "src/studyguide/objects/Person.java");
        addDemoRow(list, "Concurrency, ExecutorService, ForkJoin",
                "concurrency",
                "src/studyguide/guide/ConcurrencyDemo.java",
                "src/studyguide/guide/SumTask.java");
        addDemoRow(list, "TCP, UDP, serialized objects over TCP",
                "network",
                "src/studyguide/guide/NetworkDemo.java",
                "src/studyguide/objects/Person.java");
        addNetworkClassRow(list, "UDP Server - run first",
                "studyguide.network.UDPServer",
                "src/studyguide/network/UDPServer.java");
        addNetworkClassRow(list, "UDP Client - run after UDP Server",
                "studyguide.network.UDPClient",
                "src/studyguide/network/UDPClient.java");
        addNetworkClassRow(list, "UDP Serialized Object Server - run first",
                "studyguide.network.UDPObjectServer",
                "src/studyguide/network/UDPObjectServer.java");
        addNetworkClassRow(list, "UDP Serialized Object Client - run after object server",
                "studyguide.network.UDPObjectClient",
                "src/studyguide/network/UDPObjectClient.java");
        addNetworkClassRow(list, "TCP Server - run first",
                "studyguide.network.TCPServer",
                "src/studyguide/network/TCPServer.java");
        addNetworkClassRow(list, "TCP Client - run after TCP Server",
                "studyguide.network.TCPClient",
                "src/studyguide/network/TCPClient.java");
        addDemoRow(list, "Singleton, Factory, lambdas",
                "patterns",
                "src/studyguide/guide/PatternsDemo.java",
                "src/studyguide/objects/VehicleFactory.java");
        addDemoRow(list, "JDBC, XML, JSON, RegEx, NIO",
                "data-formats",
                "src/studyguide/guide/DataFormatsDemo.java",
                null);
        addDemoRow(list, "EXAM: Inchirieri de masini",
                "exam-rental",
                "src/studyguide/guide/ExamRentalSubjectDemo.java",
                "src/studyguide/objects/rental/Masina.java");
        addDemoRow(list, "EXAM: Vanzarea apartamentelor",
                "exam-apartment",
                "src/studyguide/guide/ExamApartmentSubjectDemo.java",
                "src/studyguide/objects/apartment/Apartament.java");
        addDemoRow(list, "EXAM: SQLite, MongoDB, Swing template",
                "exam-external-libs",
                "src/studyguide/guide/ExamExternalLibrariesDemo.java",
                null);
        addDemoRow(list, "Swing GUI: MVC callback demo",
                "swing-mvc",
                "src/studyguide/guide/SwingMvcDemo.java",
                "src/studyguide/objects/CounterController.java");

        JScrollPane scrollPane = new JScrollPane(list);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        return scrollPane;
    }

    private JPanel createFooter() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(0, 12, 12, 12));

        JButton openObjectsFolderButton = new JButton("Open objects folder");
        openObjectsFolderButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                openPath("src/studyguide/objects");
            }
        });

        JButton openGuideFolderButton = new JButton("Open guide folder");
        openGuideFolderButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                openPath("src/studyguide/guide");
            }
        });

        JPanel buttons = new JPanel();
        buttons.add(openObjectsFolderButton);
        buttons.add(openGuideFolderButton);

        panel.add(buttons, BorderLayout.EAST);
        return panel;
    }

    private void addDemoRow(JPanel list, String labelText, final String demoId, final String demoPath, final String objectPath) {
        JPanel row = new JPanel(new BorderLayout(8, 8));
        row.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createEtchedBorder(),
                BorderFactory.createEmptyBorder(8, 8, 8, 8)));

        JLabel label = new JLabel(labelText);

        JButton runDemoButton = new JButton("Run demo");
        runDemoButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                runSingleDemoInCmd(demoId);
            }
        });

        JButton openDemoButton = new JButton("Open demo code");
        openDemoButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                openPath(demoPath);
            }
        });

        JPanel buttons = new JPanel();
        buttons.add(runDemoButton);
        buttons.add(openDemoButton);

        if (objectPath != null) {
            JButton openObjectButton = new JButton("Open object code");
            openObjectButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent event) {
                    openPath(objectPath);
                }
            });
            buttons.add(openObjectButton);
        }

        row.add(label, BorderLayout.CENTER);
        row.add(buttons, BorderLayout.EAST);
        list.add(row);
    }

    private void addNetworkClassRow(JPanel list, String labelText, final String mainClass, final String sourcePath) {
        JPanel row = new JPanel(new BorderLayout(8, 8));
        row.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createEtchedBorder(),
                BorderFactory.createEmptyBorder(8, 8, 8, 8)));

        JLabel label = new JLabel(labelText);

        JButton runClassButton = new JButton("Run class");
        runClassButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                runJavaClassInCmd(mainClass);
            }
        });

        JButton openCodeButton = new JButton("Open code");
        openCodeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                openPath(sourcePath);
            }
        });

        JPanel buttons = new JPanel();
        buttons.add(runClassButton);
        buttons.add(openCodeButton);

        row.add(label, BorderLayout.CENTER);
        row.add(buttons, BorderLayout.EAST);
        list.add(row);
    }

    private void runAllDemosInCmd() {
        try {
            /*
             * Windows "start" opens a separate CMD window.
             * compile-run.bat compiles all source files, then runs studyguide.Main.
             */
            startCmdWindow("Study Guide Demos", "compile-run.bat");
        } catch (IOException ex) {
            showError("Could not start CMD", ex);
        }
    }

    private void runSingleDemoInCmd(String demoId) {
        try {
            /*
             * Opens a separate CMD window and runs only the selected demo.
             * run-demo.bat delegates to PowerShell so paths with spaces work correctly.
             */
            startCmdWindow("Study Guide Demo - " + demoId, "run-demo.bat", demoId);
        } catch (IOException ex) {
            showError("Could not start selected demo", ex);
        }
    }

    private void runJavaClassInCmd(String mainClass) {
        try {
            startCmdWindow("Study Guide Class - " + mainClass, "run-class.bat", mainClass);
        } catch (IOException ex) {
            showError("Could not start Java class", ex);
        }
    }

    private void startCmdWindow(String title, String scriptName, String... args) throws IOException {
        File script = new File(projectRoot, scriptName);
        if (!script.exists()) {
            throw new IOException("Script not found: " + script.getAbsolutePath());
        }

        /*
         * CMD start syntax is sensitive:
         *   start "window title" cmd.exe /k "absolute-script-path" args
         *
         * Using absolute script paths keeps the GUI buttons working even when
         * the project folder contains spaces, such as "SEM 2" or "Study Guide".
         */
        List<String> command = new ArrayList<String>();
        command.add("cmd.exe");
        command.add("/c");
        command.add("start");
        command.add(title);
        command.add("cmd.exe");
        command.add("/k");
        command.add(script.getAbsolutePath());
        for (String arg : args) {
            command.add(arg);
        }

        new ProcessBuilder(command)
                .directory(projectRoot)
                .start();
    }

    private void openPath(String relativePath) {
        File target = new File(projectRoot, relativePath);
        if (!target.exists()) {
            JOptionPane.showMessageDialog(this, "Path not found:\n" + target.getAbsolutePath(),
                    "Missing file", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            if (Desktop.isDesktopSupported()) {
                Desktop.getDesktop().open(target);
            } else {
                new ProcessBuilder("cmd.exe", "/c", "start", "", target.getAbsolutePath())
                        .directory(projectRoot)
                        .start();
            }
        } catch (IOException ex) {
            showError("Could not open path", ex);
        }
    }

    private void showError(String title, Exception ex) {
        JOptionPane.showMessageDialog(this, ex.getMessage(), title, JOptionPane.ERROR_MESSAGE);
    }
}
