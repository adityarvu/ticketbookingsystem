package ui;

import javax.swing.*;
import java.awt.*;
import models.User;

public class SidebarUI {

    public static JPanel create(User user, JFrame frame) {

        JPanel sidebar = new JPanel();
        sidebar.setLayout(new GridLayout(7, 1, 10, 10));
        sidebar.setBackground(new Color(25, 25, 25));
        sidebar.setPreferredSize(new Dimension(220, 700));
        sidebar.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));

        // 🎬 LOGO
        JLabel logo = new JLabel("🎬 MovieX", SwingConstants.CENTER);
        logo.setForeground(Color.WHITE);
        logo.setFont(new Font("Segoe UI", Font.BOLD, 18));

        // 🧭 BUTTONS
        JButton home = createBtn("🏠 Home");
        JButton movies = createBtn("🎬 Movies");
        JButton history = createBtn("📜 History");
        JButton profile = createBtn("👤 Profile");
        JButton logout = createBtn("🚪 Logout");

        // ➕ ADD COMPONENTS
        sidebar.add(logo);
        sidebar.add(home);
        sidebar.add(movies);
        sidebar.add(history);
        sidebar.add(profile);
        sidebar.add(new JLabel()); // spacer
        sidebar.add(logout);

        // 🔗 ACTIONS

        home.addActionListener(e -> {
            frame.dispose();
            DashboardUI.show(user);
        });

        movies.addActionListener(e -> {
            frame.dispose();
            MovieSelectionUI.show(user);
        });

        history.addActionListener(e -> {
            HistoryUI.show(user);
        });

        profile.addActionListener(e -> {
            JOptionPane.showMessageDialog(frame,
                    "👤 Username: " + user.getUsername() +
                    "\n🎟️ Movie Booking User");
        });

        logout.addActionListener(e -> {
            frame.dispose();
            LoginUI.show();
        });

        return sidebar;
    }

    // 🎨 BUTTON STYLE + HOVER EFFECT
    private static JButton createBtn(String text) {

        JButton btn = new JButton(text);
        btn.setFocusPainted(false);
        btn.setBackground(new Color(40, 40, 40));
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // ✨ Hover effect
        btn.addMouseListener(new java.awt.event.MouseAdapter() {

            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(new Color(220, 53, 69));
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(new Color(40, 40, 40));
            }
        });

        return btn;
    }
}