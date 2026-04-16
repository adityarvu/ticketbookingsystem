package ui;

import javax.swing.*;
import java.awt.*;
import models.User;

public class SeatSelectionUI {

    public static void show(User user, String movieName) {

        JFrame frame = new JFrame("🎟️ Select Seats");
        frame.setSize(900, 650);
        frame.setLayout(new BorderLayout());
        frame.getContentPane().setBackground(new Color(18, 18, 18));

        // 🎬 SCREEN
        JLabel screen = new JLabel("SCREEN", SwingConstants.CENTER);
        screen.setOpaque(true);
        screen.setBackground(Color.GRAY);
        screen.setForeground(Color.WHITE);
        screen.setFont(new Font("Segoe UI", Font.BOLD, 14));
        screen.setPreferredSize(new Dimension(900, 40));

        // 🪑 SEAT PANEL
        JPanel panel = new JPanel(new GridLayout(6, 12, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        panel.setBackground(new Color(18, 18, 18));

        String rows = "ABCDEF";

        for (int i = 0; i < rows.length(); i++) {
            for (int j = 1; j <= 12; j++) {

                // 🎯 Skip middle for aisle
                if (j == 6 || j == 7) {
                    panel.add(new JLabel(""));
                    continue;
                }

                String seat = rows.charAt(i) + String.valueOf(j);
                JButton btn = new JButton(seat);

                btn.setBackground(Color.LIGHT_GRAY);
                btn.setFocusPainted(false);
                btn.setFont(new Font("Segoe UI", Font.BOLD, 10));

                // ❌ Random booked seats
                if (Math.random() < 0.2) {
                    btn.setBackground(Color.RED);
                    btn.setEnabled(false);
                }

                btn.addActionListener(e -> {
                    btn.setBackground(Color.GREEN);
                    frame.dispose();

                    PaymentUI.show(user, movieName, seat);
                });

                panel.add(btn);
            }
        }

        // 🎨 LEGEND
        JPanel legend = new JPanel();
        legend.setBackground(new Color(18, 18, 18));

        legend.add(createLegend("Available", Color.LIGHT_GRAY));
        legend.add(createLegend("Selected", Color.GREEN));
        legend.add(createLegend("Booked", Color.RED));

        // ➕ ADD ALL
        frame.add(screen, BorderLayout.NORTH);
        frame.add(panel, BorderLayout.CENTER);
        frame.add(legend, BorderLayout.SOUTH);

        frame.setVisible(true);
    }

    // 🎨 LEGEND BOX
    private static JPanel createLegend(String text, Color color) {

        JPanel box = new JPanel(new FlowLayout());
        box.setBackground(new Color(18, 18, 18));

        JPanel colorBox = new JPanel();
        colorBox.setBackground(color);
        colorBox.setPreferredSize(new Dimension(15, 15));

        JLabel label = new JLabel(text);
        label.setForeground(Color.WHITE);

        box.add(colorBox);
        box.add(label);

        return box;
    }
}