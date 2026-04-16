package ui;

import javax.swing.*;
import java.awt.*;
import models.User;
import services.BookingService;

public class PaymentUI {

    public static void show(User user, String movieName, String seat) {

        JFrame frame = new JFrame("💳 Payment");
        frame.setSize(500, 450);
        frame.setLocationRelativeTo(null);

        // 🌙 Background
        JPanel background = new JPanel(new GridBagLayout());
        background.setBackground(new Color(18, 18, 18));

        // 💳 Card Panel
        JPanel card = new JPanel();
        card.setPreferredSize(new Dimension(350, 300));
        card.setBackground(new Color(35, 35, 35));
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // 🎬 Title
        JLabel title = new JLabel("Payment Summary", SwingConstants.CENTER);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));

        // 📖 Details
        JLabel movie = new JLabel("🎬 " + movieName);
        movie.setForeground(Color.LIGHT_GRAY);

        JLabel seatLabel = new JLabel("🪑 Seat: " + seat);
        seatLabel.setForeground(Color.LIGHT_GRAY);

        JLabel price = new JLabel("💰 Amount: ₹250");
        price.setForeground(Color.WHITE);
        price.setFont(new Font("Segoe UI", Font.BOLD, 14));

        // 💳 Payment Button
        JButton payBtn = new JButton("Pay Now");
        payBtn.setBackground(new Color(220, 53, 69));
        payBtn.setForeground(Color.WHITE);
        payBtn.setFocusPainted(false);
        payBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        payBtn.setMaximumSize(new Dimension(200, 40));
        payBtn.setAlignmentX(Component.CENTER_ALIGNMENT);

        // ➕ Add components
        card.add(title);
        card.add(Box.createRigidArea(new Dimension(0, 15)));
        card.add(movie);
        card.add(Box.createRigidArea(new Dimension(0, 10)));
        card.add(seatLabel);
        card.add(Box.createRigidArea(new Dimension(0, 10)));
        card.add(price);
        card.add(Box.createRigidArea(new Dimension(0, 20)));
        card.add(payBtn);

        background.add(card);
        frame.add(background);

        BookingService service = new BookingService();

        // 💳 PAYMENT LOGIC
        payBtn.addActionListener(e -> {

            service.book(user.getUsername(), movieName, seat);

            JOptionPane.showMessageDialog(frame,
                    "🎉 Booking Confirmed!\n\n🎬 " + movieName +
                    "\n🪑 Seat: " + seat);

            frame.dispose();
            DashboardUI.show(user);
        });

        frame.setVisible(true);
    }
}