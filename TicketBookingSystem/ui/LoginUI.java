package ui;

import javax.swing.*;
import java.awt.*;
import services.UserService;
import models.User;

public class LoginUI {

    public static void show() {

        JFrame frame = new JFrame("🎬 MovieX Login");
        frame.setSize(500, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        // 🌙 Background Panel
        JPanel background = new JPanel(new GridBagLayout());
        background.setBackground(new Color(18, 18, 18));

        // 💳 Login Card
        JPanel card = new JPanel();
        card.setPreferredSize(new Dimension(300, 350));
        card.setBackground(new Color(35, 35, 35));
        card.setLayout(new GridLayout(6, 1, 10, 10));
        card.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // 🎬 Title
        JLabel title = new JLabel("🎬 MovieX", SwingConstants.CENTER);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));

        // 👤 Username
        JTextField username = new JTextField();
        styleField(username, "Username");

        // 🔒 Password
        JPasswordField password = new JPasswordField();
        styleField(password, "Password");

        // 🔘 Buttons
        JButton loginBtn = new JButton("Login");
        styleButton(loginBtn);

        JButton registerBtn = new JButton("Create Account");
        styleButton(registerBtn);

        // ➕ Add to card
        card.add(title);
        card.add(username);
        card.add(password);
        card.add(loginBtn);
        card.add(registerBtn);

        background.add(card);
        frame.add(background);

        // 🔗 LOGIC
        UserService userService = new UserService();

        loginBtn.addActionListener(e -> {
            User user = userService.login(
                    username.getText(),
                    new String(password.getPassword())
            );

            if (user != null) {
                frame.dispose();
                DashboardUI.show(user);
            } else {
                JOptionPane.showMessageDialog(frame, "Invalid Login ❌");
            }
        });

        registerBtn.addActionListener(e -> {
            frame.dispose();
            RegisterUI.show();
        });

        frame.setVisible(true);
    }

    // 🎨 Input Styling
    private static void styleField(JTextField field, String placeholder) {
        field.setBackground(new Color(50, 50, 50));
        field.setForeground(Color.WHITE);
        field.setCaretColor(Color.WHITE);
        field.setBorder(BorderFactory.createTitledBorder(placeholder));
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