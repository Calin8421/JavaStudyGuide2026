package studyguide.objects;

import java.awt.BorderLayout;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

/*
 * SWING MVC VIEW
 *
 * The view owns the visual components.
 * It should display data, but it should not decide business rules.
 */
public class CounterView extends JFrame {
    private static final long serialVersionUID = 1L;

    /*
     * BUTTON CREATION HAPPENS HERE.
     *
     * These are real Swing button objects.
     * The text inside new JButton(...) is what the user sees on screen.
     */
    private final JButton decrementButton = new JButton("Decrease -1");
    private final JButton resetButton = new JButton("Reset to 0");
    private final JButton incrementButton = new JButton("Increase +1");

    private final JLabel valueLabel = new JLabel("0", SwingConstants.CENTER);
    private final JLabel statusLabel = new JLabel("counter is exactly zero", SwingConstants.CENTER);

    public CounterView() {
        super("Swing MVC Callback Demo");
        setSize(420, 210);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));

        add(createDisplayPanel(), BorderLayout.CENTER);
        add(createButtonPanel(), BorderLayout.SOUTH);
    }

    private JPanel createDisplayPanel() {
        /*
         * VIEW RESPONSIBILITY:
         * This panel displays output from the model.
         * It does not calculate the counter value.
         */
        JPanel center = new JPanel(new GridLayout(2, 1, 4, 4));
        center.setBorder(BorderFactory.createEmptyBorder(12, 12, 4, 12));
        center.add(valueLabel);
        center.add(statusLabel);
        return center;
    }

    private JPanel createButtonPanel() {
        /*
         * BUTTON LAYOUT HAPPENS HERE.
         *
         * The View only places buttons on the window.
         * The View does NOT decide what happens when they are clicked.
         */
        JPanel buttons = new JPanel();
        buttons.add(decrementButton);
        buttons.add(resetButton);
        buttons.add(incrementButton);
        return buttons;
    }

    public JButton getIncrementButton() {
        return incrementButton;
    }

    public JButton getDecrementButton() {
        return decrementButton;
    }

    public JButton getResetButton() {
        return resetButton;
    }

    public void showCounter(int value, String status) {
        valueLabel.setText("Counter value: " + value);
        statusLabel.setText("Model says: " + status);
    }
}

