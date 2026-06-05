package studyguide.objects;

/** MVC controller: connects user callbacks to model/view updates. */
public class CounterController {
    public CounterController(final CounterModel model, final CounterView view) {
        // Callback mechanism: button click triggers this listener.
        view.getButton().addActionListener(event -> view.setCounterText(String.valueOf(model.incrementAndGet())));
    }
}

