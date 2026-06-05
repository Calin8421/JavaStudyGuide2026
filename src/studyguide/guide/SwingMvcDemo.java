package studyguide.guide;

import javax.swing.SwingUtilities;

import studyguide.objects.CounterController;
import studyguide.objects.CounterModel;
import studyguide.objects.CounterView;

/** Demonstrates Swing GUI code with MVC and callback listeners. */
public class SwingMvcDemo {
    public static void explain() {
        StudyPrinter.section("SWING GUI + MVC/MVP CALLBACKS");

        System.out.println("\n[1] SWING = standard JDK desktop GUI toolkit");
        System.out.println("CounterView extends JFrame, creates JLabel/JButton components, and controls layout.");
        System.out.println("Buttons are created in CounterView with new JButton(\"Decrease -1\"), new JButton(\"Reset to 0\"), and new JButton(\"Increase +1\").");
        System.out.println("Main idea: Swing is built into the JDK, so this GUI compiles without external libraries.");

        System.out.println("\n[2] MVC = Model, View, Controller separation");
        System.out.println("Model: CounterModel stores the counter value and business rules.");
        System.out.println("View: CounterView displays labels/buttons but does not change the counter itself.");
        System.out.println("Controller: CounterController listens for button clicks and updates model + view.");

        System.out.println("\n[3] CALLBACK = code executed later by the GUI event loop");
        System.out.println("Button logic is in CounterController: addActionListener(...) connects each button to a handler method.");
        System.out.println("Increase button calls handleIncrementClick(), Decrease calls handleDecrementClick(), Reset calls handleResetClick().");
        System.out.println("Main idea: the program waits for user events; button clicks call controller code.");

        System.out.println("\nRun this demo from the GUI or command line with: .\\run-demo.ps1 swing-mvc");
    }

    public static void launch() {
        explain();
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                CounterModel model = new CounterModel();
                CounterView view = new CounterView();
                new CounterController(model, view);
                view.setVisible(true);
            }
        });
    }
}

