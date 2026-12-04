import java.awt.*;
import javax.swing.*;

/** Main menu after login. */
public class DashboardPanel extends JPanel {
    private final JLabel heading = Ui.heading("Dashboard");
    private final JComboBox<String> category = new JComboBox<>(QuestionBank.CATEGORIES);

    public DashboardPanel(QuizApp app) {
        setLayout(new BorderLayout());
        JPanel page = Ui.page();
        JPanel card = Ui.card();

        card.add(heading);
        card.add(Ui.gap(20));
        card.add(Ui.text("Select category"));
        card.add(Ui.gap(6));
        category.setFont(new Font("SansSerif", Font.PLAIN, 15));
        card.add(Ui.wide(category, 300));
        card.add(Ui.gap(14));

        JButton start = Ui.button("Start Quiz", Ui.PRIMARY);
        JButton history = Ui.button("View Score History", Ui.PRIMARY);
        JButton board = Ui.button("Leaderboard", Ui.PRIMARY);
        JButton logout = Ui.button("Logout", Ui.GRAY);
        card.add(Ui.wide(start, 300));
        card.add(Ui.gap(8));
        card.add(Ui.wide(history, 300));
        card.add(Ui.gap(8));
        card.add(Ui.wide(board, 300));
        card.add(Ui.gap(8));
        card.add(Ui.wide(logout, 300));

        start.addActionListener(e -> app.startQuiz(category.getSelectedIndex()));
        history.addActionListener(e -> app.showHistory());
        board.addActionListener(e -> app.showLeaderboard());
        logout.addActionListener(e -> app.logout());

        page.add(card);
        add(page, BorderLayout.CENTER);
    }

    void setUser(String name) {
        heading.setText("Welcome, " + name);
    }
}