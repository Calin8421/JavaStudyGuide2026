package studyguide;

import studyguide.guide.BasicsDemo;
import studyguide.guide.CollectionsDemo;
import studyguide.guide.ConcurrencyDemo;
import studyguide.guide.DataFormatsDemo;
import studyguide.guide.ExamApartmentSubjectDemo;
import studyguide.guide.ExamExternalLibrariesDemo;
import studyguide.guide.ExamRentalSubjectDemo;
import studyguide.guide.InterfacesDemo;
import studyguide.guide.IoSerializationDemo;
import studyguide.guide.NetworkDemo;
import studyguide.guide.ObjectMethodsDemo;
import studyguide.guide.OopDemo;
import studyguide.guide.PatternsDemo;
import studyguide.guide.ReflectionDemo;
import studyguide.guide.SwingMvcDemo;

/**
 * Runs one selected demo.
 *
 * The GUI calls this class when the user clicks an individual "Run demo" button.
 */
public class DemoRunner {
    public static void main(String[] args) throws Exception {
        if (args.length == 0) {
            System.out.println("Usage: java studyguide.DemoRunner <demo-id>");
            return;
        }

        String demoId = args[0];
        System.out.println("JAVA STUDY GUIDE - single demo: " + demoId + "\n");

        if ("object-methods".equals(demoId)) {
            ObjectMethodsDemo.run();
        } else if ("basics".equals(demoId)) {
            BasicsDemo.run();
        } else if ("oop".equals(demoId)) {
            OopDemo.run();
        } else if ("interfaces".equals(demoId)) {
            InterfacesDemo.run();
        } else if ("io".equals(demoId)) {
            IoSerializationDemo.run();
        } else if ("reflection".equals(demoId)) {
            ReflectionDemo.run();
        } else if ("collections".equals(demoId)) {
            CollectionsDemo.run();
        } else if ("concurrency".equals(demoId)) {
            ConcurrencyDemo.run();
        } else if ("network".equals(demoId)) {
            NetworkDemo.run();
        } else if ("patterns".equals(demoId)) {
            PatternsDemo.run();
        } else if ("data-formats".equals(demoId) || "data".equals(demoId) || "xml".equals(demoId) || "nio".equals(demoId)) {
            DataFormatsDemo.run();
        } else if ("exam-rental".equals(demoId)) {
            ExamRentalSubjectDemo.run();
        } else if ("exam-apartment".equals(demoId)) {
            ExamApartmentSubjectDemo.run();
        } else if ("exam-external-libs".equals(demoId)) {
            ExamExternalLibrariesDemo.run();
        } else if ("swing-mvc".equals(demoId)) {
            SwingMvcDemo.launch();
        } else {
            System.out.println("Unknown demo id: " + demoId);
        }
    }
}
