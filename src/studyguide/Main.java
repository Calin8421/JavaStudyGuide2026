package studyguide;

import studyguide.guide.*;

/**
 * Program entry point.
 *
 * Main should stay small: it only chooses which study-guide demos to run.
 * The actual examples live in separate classes so the project looks like a
 * normal Java application instead of one giant file.
 */
public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println("JAVA STUDY GUIDE - runnable examples\n");

        ObjectMethodsDemo.run();
        BasicsDemo.run();
        OopDemo.run();
        InterfacesDemo.run();
        IoSerializationDemo.run();
        ReflectionDemo.run();
        CollectionsDemo.run();
        ConcurrencyDemo.run();
        NetworkDemo.run();
        PatternsDemo.run();
        DataFormatsDemo.run();
        ExamRentalSubjectDemo.run();
        ExamApartmentSubjectDemo.run();
        ExamExternalLibrariesDemo.run();

        // Swing is GUI code. It is available, but not opened automatically during console study.
        System.out.println("\nSwing/MVC example class exists: studyguide.guide.SwingMvcDemo.launch();");
    }
}
