package studyguide.objects;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/*
 * SWING MVC CONTROLLER
 *
 * The controller connects user actions to model updates and view refreshes.
 */
public class CounterController {
    private final CounterModel model;
    private final CounterView view;

    public CounterController(final CounterModel model, final CounterView view) {
        this.model = model;
        this.view = view;

        /*
         * BUTTON LOGIC HAPPENS HERE.
         *
         * The View created the buttons.
         * The Controller decides what each button click does.
         *
         * addActionListener(...) registers a callback:
         * Swing calls actionPerformed(...) later when the user clicks the button.
         */
        view.getIncrementButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                handleIncrementClick();
            }
        });

        view.getDecrementButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                handleDecrementClick();
            }
        });

        view.getResetButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                handleResetClick();
            }
        });

        refreshView();
    }

    private void handleIncrementClick() {
        /*
         * User clicked "Increase +1".
         * Controller asks the Model to change data, then refreshes the View.
         */
        model.incrementAndGet();
        refreshView();
    }

    private void handleDecrementClick() {
        /*
         * User clicked "Decrease -1".
         * Business data changes in the Model, not directly in the label.
         */
        model.decrementAndGet();
        refreshView();
    }

    private void handleResetClick() {
        /*
         * User clicked "Reset to 0".
         * The Model resets the value; the View only displays the new state.
         */
        model.resetAndGet();
        refreshView();
    }

    private void refreshView() {
        /*
         * Update the visible labels after any button action.
         */
        view.showCounter(model.getValue(), model.describeValue());
    }
}

