import java.awt.*;
import javax.swing.*;

/** Result screen after the quiz. */
public class ResultPanel extends JPanel {
    private final JLabel thanks = Ui.text("");
    private final JLabel correct = Ui.text("");
    private final JLabel score = Ui.heading("");

    public ResultPanel(QuizApp app) {
        setLayout(new BorderLayout());
        JPanel page = Ui.page();
        JPanel card = Ui.card();

        card.add(Ui.heading("Result"));
        card.add(Ui.gap(16));
        card.add(thanks);
        card.add(Ui.gap(10));
        card.add(correct);
        card.add(Ui.gap(10));
        score.setForeground(Ui.PRIMARY);
        card.add(score);
        card.add(Ui.gap(20));

        JButton back = Ui.button("Back to Dashboard", Ui.PRIMARY);
        back.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.add(back);
        back.addActionListener(e -> app.showDashboard());

        page.add(card);
        add(page, BorderLayout.CENTER);
    }

    void setResult(String name, int points, int right, int total) {
        thanks.setText("Thank you " + name + " for playing Quiz Master Pro");
        correct.setText("Correct answers: " + right + " / " + total);
        score.setText("Your score is " + points);
    }
}