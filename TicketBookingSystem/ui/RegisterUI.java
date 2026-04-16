package ui;

import javax.swing.*;
import java.awt.*;
import services.UserService;

public class RegisterUI {

    public static void show() {

        JFrame frame = new JFrame("🎬 MovieX Register");
        frame.setSize(500, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        // 🌙 Background
        JPanel background = new JPanel(new GridBagLayout());
        background.setBackground(new Color(18, 18, 18));

        // 💳 Card
        JPanel card = new JPanel();
        card.setPreferredSize(new Dimension(300, 350));
        card.setBackground(new Color(35, 35, 35));
        card.setLayout(new GridLayout(6, 1, 10, 10));
        card.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // 🎬 Title
        JLabel title = new JLabel("Create Account", SwingConstants.CENTER);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));

        // 👤 Username
        JTextField username = new JTextField();
        styleField(username, "Username");

        // 🔒 Password
        JPasswordField password = new JPasswordField();
        styleField(password, "Password");

        // 🔘 Buttons
        JButton registerBtn = new JButton("Register");
        styleButton(registerBtn);

        JButton backBtn = new JButton("Back to Login");
        styleButton(backBtn);

        // ➕ Add components
        card.add(title);
        card.add(username);
        card.add(password);
        card.add(registerBtn);
        card.add(backBtn);

        background.add(card);
        frame.add(background);

        UserService service = new UserService();

        // 🔗 Register Logic
        registerBtn.addActionListener(e -> {

            if (username.getText().isEmpty() || password.getPassword().length == 0) {
                JOptionPane.showMessageDialog(frame, "Please fill all fields ⚠️");
                return;
            }

            service.register(username.getText(), new String(password.getPassword()));

            JOptionPane.showMessageDialog(frame, "Registered Successfully 🎉");

            frame.dispose();
            LoginUI.show();
        });

        // 🔙 Back to login
        backBtn.addActionListener(e -> {
            frame.dispose();
            LoginUI.show();
        });

        frame.setVisible(true);
    }

    // 🎨 Field Styling
    private static void styleField(JTextField field, String title) {
        field.setBackground(new Color(50, 50, 50));
        field.setForeground(Color.WHITE);
        field.setCaretColor(Color.WHITE);
        field.setBorder(BorderFactory.createTitledBorder(title));
    }

    // 🎨 Button Styling
    private static void styleButton(JButton btn) {
        btn.setBackground(new Color(220, 53, 69));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }
}