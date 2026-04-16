package ui;

import javax.swing.*;
import java.awt.*;
import java.net.URL;

import java.util.List;
import java.util.Map;
import java.util.ArrayList;
import java.util.HashMap;

import models.User;
import services.MovieAPIService;

public class MovieSelectionUI {

    public static void show(User user) {

        JFrame frame = new JFrame("🎬 MovieX");
        frame.setSize(1200, 750);
        frame.setLayout(new BorderLayout());

        // 🔝 HEADER
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(20, 20, 20));
        header.setPreferredSize(new Dimension(1200, 60));

        JButton back = new JButton("⬅");
        back.setBackground(new Color(220, 53, 69));
        back.setForeground(Color.WHITE);

        JLabel logo = new JLabel("🎬 MovieX", SwingConstants.CENTER);
        logo.setForeground(Color.WHITE);
        logo.setFont(new Font("Segoe UI", Font.BOLD, 20));

        JTextField search = new JTextField();
        search.setPreferredSize(new Dimension(200, 30));
        search.setBackground(new Color(40, 40, 40));
        search.setForeground(Color.WHITE);

        header.add(back, BorderLayout.WEST);
        header.add(logo, BorderLayout.CENTER);
        header.add(search, BorderLayout.EAST);

        // 🎥 BANNER
        JPanel banner = new JPanel();
        banner.setPreferredSize(new Dimension(1200, 150));
        banner.setBackground(new Color(35, 35, 35));

        JLabel bannerText = new JLabel("🔥 Now Showing Blockbusters", SwingConstants.CENTER);
        bannerText.setForeground(Color.WHITE);
        bannerText.setFont(new Font("Segoe UI", Font.BOLD, 22));

        banner.add(bannerText);

        // 🎬 MOVIE PANEL
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 25, 25));
        panel.setBackground(new Color(18, 18, 18));

        JScrollPane scroll = new JScrollPane(panel);
        scroll.setBorder(null);

        // 📥 FETCH MOVIES
        List<Map<String, String>> movies = MovieAPIService.getMovies();

        // 🔥 FALLBACK
        if (movies.isEmpty()) {

            Map<String, String> m1 = new HashMap<>();
            m1.put("title", "Interstellar");
            m1.put("poster", "https://via.placeholder.com/150");
            m1.put("overview", "Space exploration movie");
            m1.put("rating", "8.6");

            Map<String, String> m2 = new HashMap<>();
            m2.put("title", "KGF Chapter 2");
            m2.put("poster", "https://via.placeholder.com/150");
            m2.put("overview", "Action movie");
            m2.put("rating", "8.4");

            movies.add(m1);
            movies.add(m2);
        }

        List<Map<String, String>> filtered = new ArrayList<>(movies);

        // 🎯 LOAD MOVIES
        Runnable load = () -> {

            panel.removeAll();

            for (Map<String, String> movie : filtered) {

                JPanel card = new JPanel(new BorderLayout());
                card.setPreferredSize(new Dimension(170, 260));
                card.setBackground(new Color(35, 35, 35));
                card.setCursor(new Cursor(Cursor.HAND_CURSOR));

                try {
                    ImageIcon icon = new ImageIcon(new URL(movie.get("poster")));
                    Image img = icon.getImage().getScaledInstance(170, 200, Image.SCALE_SMOOTH);

                    JLabel pic = new JLabel(new ImageIcon(img));

                    JLabel title = new JLabel(movie.get("title"), SwingConstants.CENTER);
                    title.setForeground(Color.WHITE);

                    JLabel rating = new JLabel("⭐ " + movie.get("rating"), SwingConstants.CENTER);
                    rating.setForeground(Color.YELLOW);

                    JPanel bottom = new JPanel(new GridLayout(2, 1));
                    bottom.setBackground(new Color(35, 35, 35));
                    bottom.add(title);
                    bottom.add(rating);

                    card.add(pic, BorderLayout.CENTER);
                    card.add(bottom, BorderLayout.SOUTH);

                } catch (Exception e) {
                    card.add(new JLabel("No Image"), BorderLayout.CENTER);
                }

                // 🎯 CLICK
                card.addMouseListener(new java.awt.event.MouseAdapter() {

                    public void mouseClicked(java.awt.event.MouseEvent e) {
                        frame.dispose();
                        MovieDetailsUI.show(user, movie);
                    }

                    public void mouseEntered(java.awt.event.MouseEvent e) {
                        card.setBackground(new Color(220, 53, 69));
                    }

                    public void mouseExited(java.awt.event.MouseEvent e) {
                        card.setBackground(new Color(35, 35, 35));
                    }
                });

                panel.add(card);
            }

            panel.revalidate();
            panel.repaint();
        };

        // 🔍 SEARCH
        search.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent e) {

                String text = search.getText().toLowerCase();
                filtered.clear();

                for (Map<String, String> movie : movies) {
                    if (movie.get("title").toLowerCase().contains(text)) {
                        filtered.add(movie);
                    }
                }

                load.run();
            }
        });

        // 🔙 BACK
        back.addActionListener(e -> {
            frame.dispose();
            DashboardUI.show(user);
        });

        load.run();

        frame.add(header, BorderLayout.NORTH);
        frame.add(scroll, BorderLayout.CENTER);
        frame.add(banner, BorderLayout.SOUTH);

        frame.setVisible(true);
    }
}