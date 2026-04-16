package ui;

import javax.swing.*;
import java.awt.*;
import java.net.URL;
import java.util.Map;
import models.User;

public class MovieDetailsUI {

    public static void show(User user, Map<String, String> movie) {

        JFrame frame = new JFrame("🎬 Movie Details");
        frame.setSize(900, 600);
        frame.setLayout(new BorderLayout());
        frame.getContentPane().setBackground(new Color(18, 18, 18));

        // 🔝 HEADER
        JLabel header = new JLabel(movie.get("title"), SwingConstants.CENTER);
        header.setForeground(Color.WHITE);
        header.setFont(new Font("Segoe UI", Font.BOLD, 22));
        header.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));

        // 🎬 MAIN PANEL
        JPanel main = new JPanel(new BorderLayout(20, 20));
        main.setBackground(new Color(18, 18, 18));
        main.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // 🖼️ POSTER PANEL
        JLabel posterLabel = new JLabel();

        try {
            ImageIcon icon = new ImageIcon(new URL(movie.get("poster")));
            Image img = icon.getImage().getScaledInstance(300, 400, Image.SCALE_SMOOTH);
            posterLabel.setIcon(new ImageIcon(img));
        } catch (Exception e) {
            posterLabel.setText("No Image");
            posterLabel.setForeground(Color.WHITE);
        }

        // 📖 DETAILS PANEL
        JPanel detailsPanel = new JPanel();
        detailsPanel.setLayout(new BoxLayout(detailsPanel, BoxLayout.Y_AXIS));
        detailsPanel.setBackground(new Color(18, 18, 18));

        JLabel title = new JLabel("🎬 " + movie.get("title"));
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));

        JLabel rating = new JLabel("⭐ Rating: " + movie.get("rating"));
        rating.setForeground(Color.LIGHT_GRAY);

        JTextArea overview = new JTextArea(movie.get("overview"));
        overview.setWrapStyleWord(true);
        overview.setLineWrap(true);
        overview.setEditable(false);
        overview.setBackground(new Color(18, 18, 18));
        overview.setForeground(Color.WHITE);

        // 🔘 BUTTON
        JButton bookBtn = new JButton("🎟️ Book Now");
        bookBtn.setBackground(new Color(220, 53, 69));
        bookBtn.setForeground(Color.WHITE);
        bookBtn.setFocusPainted(false);
        bookBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        bookBtn.setMaximumSize(new Dimension(200, 40));

        bookBtn.addActionListener(e -> {
            frame.dispose();
            SeatSelectionUI.show(user, movie.get("title"));
        });

        // ➕ ADD DETAILS
        detailsPanel.add(title);
        detailsPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        detailsPanel.add(rating);
        detailsPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        detailsPanel.add(new JScrollPane(overview));
        detailsPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        detailsPanel.add(bookBtn);

        // ➕ ADD TO MAIN
        main.add(posterLabel, BorderLayout.WEST);
        main.add(detailsPanel, BorderLayout.CENTER);

        frame.add(header, BorderLayout.NORTH);
        frame.add(main, BorderLayout.CENTER);

        frame.setVisible(true);
    }
}