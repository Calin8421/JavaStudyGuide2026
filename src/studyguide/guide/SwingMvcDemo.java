package studyguide.guide;

import javax.swing.SwingUtilities;

import studyguide.objects.CounterController;
import studyguide.objects.CounterModel;
import studyguide.objects.CounterView;

/** Starts the Swing MVC demo when you want to see the GUI. */
public class SwingMvcDemo {
    public static void launch() {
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

