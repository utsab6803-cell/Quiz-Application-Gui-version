import java.awt.CardLayout;
import javax.swing.*;

/** GUI entry point. One window, screens are swapped with CardLayout. Run:  java -cp src QuizApp */
public class QuizApp extends JFrame {
    private final CardLayout cards = new CardLayout();
    private final JPanel root = new JPanel(cards);

    private final RulesPanel rules;
    private final DashboardPanel dashboard;
    private final QuizPanel quiz;
    private final ResultPanel result;
    private final HistoryPanel history;
    private final LeaderboardPanel leaderboard;

    String user;

    public QuizApp() {
        super("Quiz Master Pro");
        rules = new RulesPanel(this);
        dashboard = new DashboardPanel(this);
        quiz = new QuizPanel(this);
        result = new ResultPanel(this);
        history = new HistoryPanel(this);
        leaderboard = new LeaderboardPanel(this);

        root.add(new LoginPanel(this), "login");
        root.add(rules, "rules");
        root.add(dashboard, "dashboard");
        root.add(quiz, "quiz");
        root.add(result, "result");
        root.add(history, "history");
        root.add(leaderboard, "leaderboard");

        setContentPane(root);
        setSize(900, 650);
        setMinimumSize(new java.awt.Dimension(760, 560));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    void show(String screen) {
        cards.show(root, screen);
    }

    void onLogin(String username) {
        user = username;
        rules.setUser(username);
        show("rules");
    }

    void showDashboard() {
        dashboard.setUser(user);
        show("dashboard");
    }

    void startQuiz(int categoryIndex) {
        quiz.start(categoryIndex);
        show("quiz");
    }

    void finishQuiz(int correct, int total) {
        int score = correct * 10;
        ScoreStore.save(user, score);
        result.setResult(user, score, correct, total);
        show("result");
    }

    void showHistory() {
        history.refresh(user);
        show("history");
    }

    void showLeaderboard() {
        leaderboard.refresh();
        show("leaderboard");
    }

    void logout() {
        user = null;
        show("login");
    }

    public static void main(String[] args) {
        UserStore.ensureFiles();
        SwingUtilities.invokeLater(() -> new QuizApp().setVisible(true));
    }
}