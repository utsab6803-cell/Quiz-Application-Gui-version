import java.awt.*;
import java.util.List;
import javax.swing.*;

/** Score history of the logged-in user. */
public class HistoryPanel extends JPanel {
    private final JLabel heading = Ui.heading("Score History");
    private final JTextArea area = new JTextArea();

    public HistoryPanel(QuizApp app) {
        setLayout(new BorderLayout());
        JPanel page = Ui.page();
        JPanel card = Ui.card();
        card.setPreferredSize(new Dimension(520, 440));

        card.add(heading);
        card.add(Ui.gap(14));

        area.setEditable(false);
        area.setFont(new Font("Monospaced", Font.PLAIN, 16));
        JScrollPane sp = new JScrollPane(area);
        sp.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.add(sp);
        card.add(Ui.gap(14));

        JButton back = Ui.button("Back", Ui.GRAY);
        back.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.add(back);
        back.addActionListener(e -> app.showDashboard());

        page.add(card);
        add(page, BorderLayout.CENTER);
    }

    void refresh(String name) {
        heading.setText("Score History - " + name);
        List<Integer> h = ScoreStore.history(name);
        StringBuilder sb = new StringBuilder();
        if (h.isEmpty()) {
            sb.append("No attempts yet.");
        } else {
            for (int i = 0; i < h.size(); i++) {
                sb.append("Attempt ").append(i + 1).append(": ").append(h.get(i)).append(" points\n");
            }
        }
        area.setText(sb.toString());
        area.setCaretPosition(0);
    }
}