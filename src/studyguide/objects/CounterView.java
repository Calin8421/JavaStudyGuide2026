package studyguide.objects;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

/** MVC view: owns Swing components and display updates. */
public class CounterView extends JFrame {
    private static final long serialVersionUID = 1L;

    private final JLabel label = new JLabel("0");
    private final JButton button = new JButton("Increment");

    public CounterView() {
        super("MVC Swing Demo");
        setSize(250, 120);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        add(label, "North");
        add(button, "South");
    }

    public JButton getButton() {
        return button;
    }

    public void setCounterText(String text) {
        label.setText(text);
    }
}

