package studyguide.guide;

/** Small console helper used by all demo classes. */
final class StudyPrinter {
    private StudyPrinter() {
    }

    static void section(String name) {
        System.out.println("\n\n--- " + name + " ---");
    }
}

