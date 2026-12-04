import java.awt.*;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

/** Top 10 scores. */
public class LeaderboardPanel extends JPanel {
    private final DefaultTableModel model = new DefaultTableModel(new Object[]{"Rank", "Name", "Score"}, 0) {
        public boolean isCellEditable(int r, int c) {
            return false;
        }
    };

    public LeaderboardPanel(QuizApp app) {
        setLayout(new BorderLayout());
        JPanel page = Ui.page();
        JPanel card = Ui.card();
        card.setPreferredSize(new Dimension(520, 440));

        card.add(Ui.heading("Leaderboard - Top 10"));
        card.add(Ui.gap(14));

        JTable table = new JTable(model);
        table.setRowHeight(26);
        table.setFont(new Font("SansSerif", Font.PLAIN, 15));
        table.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 15));
        JScrollPane sp = new JScrollPane(table);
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

    void refresh() {
        model.setRowCount(0);
        List<String[]> board = ScoreStore.leaderboard();
        for (int i = 0; i < board.size(); i++) {
            model.addRow(new Object[]{i + 1, board.get(i)[0], board.get(i)[1]});
        }
    }
}