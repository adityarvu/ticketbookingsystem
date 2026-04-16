package ui;

import javax.swing.*;
import java.awt.*;
import services.BookingService;
import models.User;

public class HistoryUI {

    public static void show(User user) {

        JFrame frame = new JFrame("📜 Booking History");
        frame.setSize(500, 500);
        frame.setLocationRelativeTo(null);

        // 🌙 Background
        JPanel background = new JPanel(new GridBagLayout());
        background.setBackground(new Color(18, 18, 18));

        // 💳 Card
        JPanel card = new JPanel();
        card.setPreferredSize(new Dimension(350, 350));
        card.setBackground(new Color(35, 35, 35));
        card.setLayout(new BorderLayout());
        card.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // 📜 Title
        JLabel title = new JLabel("Your Bookings", SwingConstants.CENTER);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));

        // 📖 History Area
        JTextArea area = new JTextArea();
        area.setEditable(false);
        area.setBackground(new Color(35, 35, 35));
        area.setForeground(Color.WHITE);
        area.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        BookingService service = new BookingService();
        area.setText(service.getHistory(user.getUsername()));

        JScrollPane scroll = new JScrollPane(area);
        scroll.setBorder(null);

        // 🔘 Back Button
        JButton backBtn = new JButton("⬅ Back");
        backBtn.setBackground(new Color(220, 53, 69));
        backBtn.setForeground(Color.WHITE);
        backBtn.setFocusPainted(false);

        backBtn.addActionListener(e -> {
            frame.dispose();
            DashboardUI.show(user);
        });

        // ➕ ADD COMPONENTS
        card.add(title, BorderLayout.NORTH);
        card.add(scroll, BorderLayout.CENTER);
        card.add(backBtn, BorderLayout.SOUTH);

        background.add(card);
        frame.add(background);

        frame.setVisible(true);
    }
}