import java.awt.*;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import javax.swing.*;

/** The quiz screen: 10 questions, 15 seconds each, one 50-50 lifeline. */
public class QuizPanel extends JPanel {
    public static final int SECONDS = 15;

    private final QuizApp app;
    private final JLabel header = Ui.text("");
    private final JLabel question = new JLabel();
    private final JLabel timerLabel = new JLabel();
    private final JRadioButton[] options = new JRadioButton[4];
    private final ButtonGroup group = new ButtonGroup();
    private final JButton next = Ui.button("Next", Ui.PRIMARY);
    private final JButton lifeline = Ui.button("50-50 Lifeline", Ui.GREEN);
    private final JButton back = Ui.button("Back", Ui.GRAY);
    private final javax.swing.Timer timer;

    private List<QuestionBank.Question> questions;
    private int index, correct, timeLeft;
    private boolean lifelineUsed;

    public QuizPanel(QuizApp app) {
        this.app = app;
        setLayout(new BorderLayout());
        JPanel page = Ui.page();
        JPanel card = Ui.card();
        card.setPreferredSize(new Dimension(640, 470));

        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(Color.WHITE);
        header.setAlignmentX(Component.LEFT_ALIGNMENT);
        header.setFont(new Font("SansSerif", Font.BOLD, 15));
        timerLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        timerLabel.setForeground(Ui.RED);
        top.add(header, BorderLayout.WEST);
        top.add(timerLabel, BorderLayout.EAST);
        top.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        card.add(top);
        card.add(Ui.gap(18));

        question.setFont(new Font("SansSerif", Font.BOLD, 20));
        question.setForeground(Ui.DARK);
        question.setAlignmentX(Component.LEFT_ALIGNMENT);
        JPanel qWrap = new JPanel(new BorderLayout());
        qWrap.setBackground(Color.WHITE);
        qWrap.add(question, BorderLayout.CENTER);
        qWrap.setMaximumSize(new Dimension(Integer.MAX_VALUE, 80));
        card.add(qWrap);
        card.add(Ui.gap(14));

        for (int i = 0; i < 4; i++) {
            JRadioButton r = new JRadioButton();
            r.setFont(new Font("SansSerif", Font.PLAIN, 17));
            r.setBackground(Color.WHITE);
            r.setFocusPainted(false);
            options[i] = r;
            group.add(r);
            JPanel wrap = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
            wrap.setBackground(Color.WHITE);
            wrap.add(r);
            wrap.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
            card.add(wrap);
            card.add(Ui.gap(6));
        }
        card.add(Box.createVerticalGlue());

        JPanel row = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 0));
        row.setBackground(Color.WHITE);
        row.add(back);
        row.add(lifeline);
        row.add(next);
        card.add(row);

        timer = new javax.swing.Timer(1000, e -> {
            timeLeft--;
            updateTimer();
            if (timeLeft <= 0) commitAndAdvance();
        });

        next.addActionListener(e -> commitAndAdvance());
        lifeline.addActionListener(e -> useLifeline());
        back.addActionListener(e -> {
            timer.stop();
            int c = JOptionPane.showConfirmDialog(this,
                    "Quit this quiz? Your progress will be lost.", "Back",
                    JOptionPane.YES_NO_OPTION);
            if (c == JOptionPane.YES_OPTION) {
                app.showDashboard();
            } else {
                timer.start();
            }
        });

        page.add(card);
        add(page, BorderLayout.CENTER);
    }

    void start(int categoryIndex) {
        timer.stop();
        questions = QuestionBank.get(categoryIndex);
        index = 0;
        correct = 0;
        lifelineUsed = false;
        lifeline.setEnabled(true);
        showQuestion();
    }

    private void showQuestion() {
        QuestionBank.Question q = questions.get(index);
        header.setText("Question " + (index + 1) + " of " + questions.size());
        question.setText("<html>" + q.text + "</html>");
        group.clearSelection();
        for (int i = 0; i < 4; i++) {
            options[i].setText(q.options[i]);
            options[i].setVisible(true);
        }
        next.setText(index == questions.size() - 1 ? "Submit" : "Next");
        timeLeft = SECONDS;
        updateTimer();
        timer.restart();
    }

    private void updateTimer() {
        timerLabel.setText("Time left: " + timeLeft + "s");
    }

    private void commitAndAdvance() {
        timer.stop();
        QuestionBank.Question q = questions.get(index);
        for (JRadioButton r : options) {
            if (r.isSelected() && r.getText().equals(q.answer)) correct++;
        }
        index++;
        if (index >= questions.size()) {
            app.finishQuiz(correct, questions.size());
        } else {
            showQuestion();
        }
    }

    /** Hide two wrong options (only once per quiz). */
    private void useLifeline() {
        if (lifelineUsed) return;
        lifelineUsed = true;
        lifeline.setEnabled(false);
        QuestionBank.Question q = questions.get(index);
        List<Integer> wrong = new ArrayList<>();
        for (int i = 0; i < 4; i++) if (!q.options[i].equals(q.answer)) wrong.add(i);
        Collections.shuffle(wrong);
        options[wrong.get(0)].setVisible(false);
        options[wrong.get(1)].setVisible(false);
    }
}