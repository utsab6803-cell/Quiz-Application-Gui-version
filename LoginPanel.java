import java.awt.*;
import javax.swing.*;

/** Login / Register screen. */
public class LoginPanel extends JPanel {
    private final JTextField userField = new JTextField();
    private final JPasswordField passField = new JPasswordField();
    private final JLabel message = new JLabel(" ");

    public LoginPanel(QuizApp app) {
        setLayout(new BorderLayout());
        JPanel page = Ui.page();
        JPanel card = Ui.card();

        card.add(Ui.heading("Quiz Master Pro"));
        card.add(Ui.gap(4));
        card.add(Ui.text("Login or create a new account"));
        card.add(Ui.gap(22));

        JLabel ul = Ui.text("Username");
        ul.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(wrapLeft(ul));
        card.add(Ui.gap(4));
        card.add(Ui.wide(userField, 300));
        card.add(Ui.gap(12));

        JLabel pl = Ui.text("Password");
        card.add(wrapLeft(pl));
        card.add(Ui.gap(4));
        card.add(Ui.wide(passField, 300));
        card.add(Ui.gap(10));

        message.setFont(new Font("SansSerif", Font.PLAIN, 13));
        message.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.add(message);
        card.add(Ui.gap(10));

        JButton login = Ui.button("Login", Ui.GREEN);
        JButton register = Ui.button("Register", Ui.PRIMARY);
        JButton exit = Ui.button("Exit", Ui.GRAY);
        card.add(Ui.wide(login, 300));
        card.add(Ui.gap(8));
        card.add(Ui.wide(register, 300));
        card.add(Ui.gap(8));
        card.add(Ui.wide(exit, 300));

        login.addActionListener(e -> {
            String u = userField.getText().trim();
            String p = new String(passField.getPassword());
            if (u.isEmpty() || p.isEmpty()) {
                error("Both fields are required.");
                return;
            }
            String err = UserStore.checkLogin(u, p);
            if (err != null) {
                error(err);
                return;
            }
            passField.setText("");
            message.setText(" ");
            app.onLogin(u);
        });
        passField.addActionListener(login.getActionListeners()[0]);

        register.addActionListener(e -> {
            String u = userField.getText().trim();
            String p = new String(passField.getPassword());
            if (u.isEmpty() || p.isEmpty()) {
                error("Both fields are required.");
                return;
            }
            String err = UserStore.register(u, p);
            if (err != null) {
                error(err);
                return;
            }
            message.setForeground(Ui.GREEN);
            message.setText("Registration successful! Now press Login.");
        });

        exit.addActionListener(e -> System.exit(0));

        page.add(card);
        add(page, BorderLayout.CENTER);
    }

    private void error(String text) {
        message.setForeground(Ui.RED);
        message.setText(text);
    }

    private JPanel wrapLeft(JComponent c) {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        p.setBackground(Color.WHITE);
        p.add(c);
        Dimension d = new Dimension(300, c.getPreferredSize().height);
        p.setPreferredSize(d);
        p.setMaximumSize(d);
        p.setAlignmentX(Component.CENTER_ALIGNMENT);
        return p;
    }
}