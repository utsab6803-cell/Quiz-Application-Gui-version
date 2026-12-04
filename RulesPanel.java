import java.awt.*;
import javax.swing.*;

/** Rules screen shown after login. */
public class RulesPanel extends JPanel {
    private final JLabel heading = Ui.heading("Welcome");

    public RulesPanel(QuizApp app) {
        setLayout(new BorderLayout());
        JPanel page = Ui.page();
        JPanel card = Ui.card();

        card.add(heading);
        card.add(Ui.gap(18));
        String[] rules = {
                "1. Answer all questions sincerely.",
                "2. All questions are compulsory.",
                "3. Don't panic if others are answering faster.",
                "4. The quiz is timed per question (" + QuizPanel.SECONDS + " seconds).",
                "5. Best of luck!"
        };
        for (String r : rules) {
            JLabel l = Ui.text(r);
            l.setFont(new Font("SansSerif", Font.PLAIN, 16));
            card.add(l);
            card.add(Ui.gap(8));
        }
        card.add(Ui.gap(14));

        JPanel row = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 0));
        row.setBackground(Color.WHITE);
        JButton back = Ui.button("Back", Ui.GRAY);
        JButton next = Ui.button("Next", Ui.PRIMARY);
        row.add(back);
        row.add(next);
        card.add(row);

        back.addActionListener(e -> app.logout());
        next.addActionListener(e -> app.showDashboard());

        page.add(card);
        add(page, BorderLayout.CENTER);
    }

    void setUser(String name) {
        heading.setText("Welcome " + name + " to Quiz Master Pro");
    }
}