package ui;

import javax.swing.*;
import java.awt.*;
import models.User;

public class DashboardUI {

    public static void show(User user) {

        JFrame frame = new JFrame("🎬 MovieX");
        frame.setSize(1200, 700);
        frame.setLayout(new BorderLayout());

        // 🧭 SIDEBAR
        JPanel sidebar = SidebarUI.create(user, frame);

        // 🔝 HEADER
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(20, 20, 20));
        header.setPreferredSize(new Dimension(1200, 60));

        JLabel title = new JLabel("🎬 MovieX");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        title.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 10));

        JLabel userLabel = new JLabel("👤 " + user.getUsername());
        userLabel.setForeground(Color.LIGHT_GRAY);
        userLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 20));

        header.add(title, BorderLayout.WEST);
        header.add(userLabel, BorderLayout.EAST);

        // 🎯 MAIN PANEL
        JPanel main = new JPanel();
        main.setLayout(new BorderLayout());
        main.setBackground(new Color(15, 15, 15));

        // 🎬 HERO BANNER
        JPanel banner = new JPanel();
        banner.setPreferredSize(new Dimension(1000, 180));
        banner.setBackground(new Color(40, 40, 40));
        banner.setLayout(new BorderLayout());
        banner.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel bannerText = new JLabel("🔥 Now Showing: Blockbuster Movies");
        bannerText.setForeground(Color.WHITE);
        bannerText.setFont(new Font("Segoe UI", Font.BOLD, 22));

        banner.add(bannerText, BorderLayout.CENTER);

        // 🧱 CARD SECTION
        JPanel cards = new JPanel();
        cards.setLayout(new GridLayout(1, 3, 25, 25));
        cards.setBackground(new Color(15, 15, 15));
        cards.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        cards.add(createCard("🎬 Browse Movies", () -> {
            frame.dispose();
            MovieSelectionUI.show(user);
        }));

        cards.add(createCard("📜 Booking History", () -> {
            HistoryUI.show(user);
        }));

        cards.add(createCard("🔥 Offers", () -> {
            JOptionPane.showMessageDialog(frame,
                    "🔥 Offers:\n- Buy 1 Get 1\n- Free Popcorn Combo");
        }));

        // ➕ ADD TO MAIN
        main.add(banner, BorderLayout.NORTH);
        main.add(cards, BorderLayout.CENTER);

        frame.add(sidebar, BorderLayout.WEST);
        frame.add(header, BorderLayout.NORTH);
        frame.add(main, BorderLayout.CENTER);

        frame.setVisible(true);
    }

    // 🎨 MODERN CARD
    private static JPanel createCard(String text, Runnable action) {

        JPanel card = new JPanel();
        card.setLayout(new BorderLayout());
        card.setBackground(new Color(35, 35, 35));
        card.setCursor(new Cursor(Cursor.HAND_CURSOR));
        card.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel label = new JLabel(text, SwingConstants.CENTER);
        label.setForeground(Color.WHITE);
        label.setFont(new Font("Segoe UI", Font.BOLD, 16));

        card.add(label, BorderLayout.CENTER);

        // ✨ Hover + Click
        card.addMouseListener(new java.awt.event.MouseAdapter() {

            public void mouseClicked(java.awt.event.MouseEvent e) {
                action.run();
            }

            public void mouseEntered(java.awt.event.MouseEvent e) {
                card.setBackground(new Color(220, 53, 69));
            }

            public void mouseExited(java.awt.event.MouseEvent e) {
                card.setBackground(new Color(35, 35, 35));
            }
        });

        return card;
    }
}