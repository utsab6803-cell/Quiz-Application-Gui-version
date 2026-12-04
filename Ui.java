import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.*;

/** Small helpers so every screen looks the same. */
public class Ui {
    static final Color PRIMARY = new Color(30, 144, 255);
    static final Color GREEN = new Color(34, 139, 34);
    static final Color GRAY = new Color(120, 130, 140);
    static final Color RED = new Color(200, 60, 60);
    static final Color DARK = new Color(33, 43, 54);
    static final Color BG = new Color(240, 245, 251);

    static JButton button(String text, Color color) {
        JButton b = new JButton(text);
        b.setFont(new Font("SansSerif", Font.BOLD, 15));
        b.setBackground(color);
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        b.setContentAreaFilled(false);
        b.setOpaque(true);
        b.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                if (b.isEnabled()) b.setBackground(color.darker());
            }

            public void mouseExited(MouseEvent e) {
                b.setBackground(color);
            }
        });
        return b;
    }

    /** Full-window background that centers one card. */
    static JPanel page() {
        JPanel p = new JPanel(new GridBagLayout());
        p.setBackground(BG);
        return p;
    }

    /** White rounded-looking card with padding, children stacked vertically. */
    static JPanel card() {
        JPanel c = new JPanel();
        c.setLayout(new BoxLayout(c, BoxLayout.Y_AXIS));
        c.setBackground(Color.WHITE);
        c.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 226, 235)),
                BorderFactory.createEmptyBorder(28, 40, 28, 40)));
        return c;
    }

    static JLabel heading(String text) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("SansSerif", Font.BOLD, 24));
        l.setForeground(DARK);
        l.setAlignmentX(Component.CENTER_ALIGNMENT);
        return l;
    }

    static JLabel text(String text) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("SansSerif", Font.PLAIN, 15));
        l.setForeground(DARK);
        l.setAlignmentX(Component.CENTER_ALIGNMENT);
        return l;
    }

    static Component gap(int h) {
        return Box.createRigidArea(new Dimension(0, h));
    }

    /** Fixed width, centered. */
    static <T extends JComponent> T wide(T c, int width) {
        c.setAlignmentX(Component.CENTER_ALIGNMENT);
        int h = c.getPreferredSize().height;
        if (c instanceof javax.swing.text.JTextComponent) h = 34;
        Dimension d = new Dimension(width, h);
        c.setPreferredSize(d);
        c.setMaximumSize(d);
        return c;
    }
}